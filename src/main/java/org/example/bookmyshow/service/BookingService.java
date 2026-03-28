package org.example.bookmyshow.service;

import org.example.bookmyshow.exceptions.ShowNotFoundException;
import org.example.bookmyshow.exceptions.UserNotFoundException;
import org.example.bookmyshow.model.*;
import org.example.bookmyshow.repository.BookingRepository;
import org.example.bookmyshow.repository.ShowRepository;
import org.example.bookmyshow.repository.ShowSeatRepository;
import org.example.bookmyshow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private UserRepository userRepository;
    private ShowRepository showRepository;
    private ShowSeatRepository showSeatRepository;
    private PriceCalculator priceCalculator;
    private BookingRepository bookingRepository;
    public BookingService(UserRepository userRepository,ShowRepository showRepository,ShowSeatRepository showSeatRepository,PriceCalculator priceCalculator,BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.showRepository = showRepository;
        this.showSeatRepository = showSeatRepository;
        this.priceCalculator = priceCalculator;
        this.bookingRepository = bookingRepository;
    }
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public Booking CreateBooking(Long userId, List<Long> showSeatIds, Long showId) throws UserNotFoundException, ShowNotFoundException {
        /*
         1. get the user with the given userId.
        2. get show with the given showId.
        3. get the list showSeats with the given id's.
        ------  TAKE A LOCK -------
        4. check if all the seats are available or not.
        5. If not throw some exception.
        6. If yes, Mark the status of all the seats as blocked .
        ------- RELEASE THE LOCK ------------
        7. Save the changes in the DB as well.
        8. create the booking with pending status. [save booking obj to DB]
        9. return the booking obj.
         */
        // 1
        Optional<User> optionalUser = userRepository.findById(userId);
        if(optionalUser.isEmpty()){
            throw new UserNotFoundException("User with id: " + userId +"not found");
        }

        User user = optionalUser.get();
        // 2
        Optional<Show> optionalShow = showRepository.findById(showId);
        if(optionalShow.isEmpty()){
            throw new ShowNotFoundException("Show with id: " + showId +"not found");
        }
        Show show = optionalShow.get();
        // 3
        List<ShowSeat> showSeats=showSeatRepository.findAllById(showSeatIds);

        // 4
        // 5
        for(ShowSeat showSeat:showSeats){
            if(!showSeat.getShowSeatStatus().equals(ShowSeatStatus.AVAILABLE)){
                // homework
                throw new RuntimeException("Show seat with id: "+showSeat.getId()+" is not available");
            }
        }
        // 6
        for(ShowSeat showSeat:showSeats){
            showSeat.setShowSeatStatus(ShowSeatStatus.BLOCKED);
            // 7
            showSeatRepository.save(showSeat);
        }
        // 8
        Booking booking = new Booking();
        booking.setBookingStatus(BookingStatus.PENDING);
        booking.setCreatedAt(new Date());
        booking.setUser(user);
        booking.setShow(show);
        booking.setPayments(new ArrayList<>());
        booking.setShowSeatList(showSeats);
        booking.setAmount(priceCalculator.calculatePrice(show, showSeats));

        return bookingRepository.save(booking);

    }
}
