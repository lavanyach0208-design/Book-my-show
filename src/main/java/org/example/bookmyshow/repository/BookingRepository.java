package org.example.bookmyshow.repository;

import org.example.bookmyshow.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    @Override
    Booking save(Booking booking);
}
