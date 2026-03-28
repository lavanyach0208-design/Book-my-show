package org.example.bookmyshow.service;

import org.example.bookmyshow.dtos.LoginRequestDto;
import org.example.bookmyshow.dtos.SignUpRequestDto;
import org.example.bookmyshow.dtos.SignUpResponseDto;
import org.example.bookmyshow.exceptions.UserNotFoundException;
import org.example.bookmyshow.model.User;
import org.example.bookmyshow.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private UserRepository userRepository;
    UserService(UserRepository userRepository) {
    this.userRepository=userRepository;
    }
    public User signUp(String name, String email, String password){
       /*
       1. Check if the user already exists with the given email id.
       2. if yes, ask user to login
       2. If not, create a new user object with the given details.
       3. save it to database

        */
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        User user = new User();
        user.setName(name);
        user.setEmail(email);
       user.setPassword(bCryptPasswordEncoder.encode(password));

        return userRepository.save(user);
    }
    public User login(String email, String password) throws UserNotFoundException {
        Optional<User> optionalUser=userRepository.findByEmail(email);
        if(optionalUser.isEmpty()){
            throw new UserNotFoundException("User with email: "+email+" not found");
        }
        User user=optionalUser.get();
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        // compare the password
        // this will not work
       // if(bCryptPasswordEncoder.encode(password).equals(user.getPassword())){}
        if(bCryptPasswordEncoder.matches(password,user.getPassword())){
            // Login successfull.
            return user;
        }
        throw new RuntimeException("password mismatch");
    }


}
