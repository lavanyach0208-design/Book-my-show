package org.example.bookmyshow.repository;

import org.example.bookmyshow.model.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
    @Override
    List<ShowSeat> findAllById(Iterable<Long> showSeatIds);

    @Override
        //select * from show_seats where id IN (1, 2, 3, 4, 5)
    ShowSeat save(ShowSeat showSeat);
    /*
    Update+Insert ==> Upsert
     */
}
