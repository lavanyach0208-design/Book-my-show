package org.example.bookmyshow.controller;

import org.example.bookmyshow.dtos.*;
import org.example.bookmyshow.exceptions.UserNotFoundException;
import org.example.bookmyshow.model.User;
import org.example.bookmyshow.service.UserService;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {
    private UserService userService;
     UserController(UserService userService) {
        this.userService = userService;
    }
    public SignUpResponseDto signUp(SignUpRequestDto requestDto){
        // TODO handle exceptions
        User user= userService.signUp(requestDto.getName(), requestDto.getEmail(), requestDto.getPassword());
           SignUpResponseDto responseDto=new SignUpResponseDto();
           responseDto.setResponseStatus(ResponseStatus.SUCCESS);
           responseDto.setUserId(user.getId());
           return responseDto;
    }
    public LoginResponseDto login(LoginRequestDto requestDto){
         LoginResponseDto responseDto=new LoginResponseDto();
        try {
            User user=userService.login(requestDto.getEmail(), requestDto.getPassword());
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);
        } catch (Exception e) {
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }
}
