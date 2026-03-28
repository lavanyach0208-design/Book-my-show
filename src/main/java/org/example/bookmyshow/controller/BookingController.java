package org.example.bookmyshow.controller;

import org.example.bookmyshow.dtos.CreateBookingRequestDto;
import org.example.bookmyshow.dtos.CreateBookingResponseDto;
import org.example.bookmyshow.dtos.ResponseStatus;
import org.example.bookmyshow.model.Booking;
import org.example.bookmyshow.service.BookingService;
import org.springframework.stereotype.Controller;

@Controller
public class BookingController {
    private BookingService bookingService;
    public BookingController(BookingService bookingService) {

        this.bookingService = bookingService;
    }
    public CreateBookingResponseDto createBooking(CreateBookingRequestDto requestDto) {
        CreateBookingResponseDto responseDto = new CreateBookingResponseDto();
        try {
            Booking booking =bookingService.CreateBooking(requestDto.getUserId(), requestDto.getShowSeatIds(), requestDto.getShowId());
            responseDto.setBookingId(booking.getId());
                responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return responseDto;

    }
}
