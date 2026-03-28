package org.example.bookmyshow.repository;

import org.example.bookmyshow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // select * from users where id=userId
    @Override
    Optional<User> findById(Long aLong);
    // select * from User where email = ?
    Optional<User> findByEmail(String email);
}
/*
User_id(pk)   <-->  user(obj)

 */
