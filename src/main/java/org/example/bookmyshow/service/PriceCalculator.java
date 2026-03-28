package org.example.bookmyshow.service;

import org.example.bookmyshow.model.Seat;
import org.example.bookmyshow.model.Show;
import org.example.bookmyshow.model.ShowSeat;
import org.example.bookmyshow.model.ShowSeatType;
import org.example.bookmyshow.repository.ShowSeatTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class PriceCalculator {
    private ShowSeatTypeRepository showSeatTypeRepository;
     PriceCalculator(ShowSeatTypeRepository showSeatTypeRepository) {
        this.showSeatTypeRepository = showSeatTypeRepository;
    }
    public int calculatePrice(Show show, List<ShowSeat> showSeats) {
        int amount=0;
    List<ShowSeatType> showSeatTypes = showSeatTypeRepository.findAllByShow(show);

    for(ShowSeat showSeat : showSeats) {  // 10 seats
        for(ShowSeatType showSeatType : showSeatTypes) { // max 4 or 5  so 2 nested loop is not problem
            if(showSeat.getSeat().getSeatType().equals(showSeatType.getSeatType())) {
                amount +=  showSeatType.getPrice();
                break;
            }

        }
    }
    return amount;

    }
}
