package org.example.bookmyshow;

import org.example.bookmyshow.controller.UserController;
import org.example.bookmyshow.dtos.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BookMyShowApplicationTests {
    @Autowired
    private UserController userController;

    @Test
    void contextLoads() {
    }
    @Test
    public  void testSignUpFunctionality(){
        SignUpRequestDto requestDto = new SignUpRequestDto();
        requestDto.setName("Jashu");
        requestDto.setEmail("jashu@123.com");
        requestDto.setPassword("abcd");
        SignUpResponseDto responseDto = userController.signUp(requestDto);

        System.out.println(responseDto.getResponseStatus());

    }
    @Test   // unit test case
    public void testLogInFunctionality(){
        LoginRequestDto requestDto = new LoginRequestDto();
        requestDto.setEmail("Lavanya@123.com");
        requestDto.setPassword("abef");
        LoginResponseDto responseDto = userController.login(requestDto);
        if(responseDto.getResponseStatus().equals(ResponseStatus.SUCCESS)){
            System.out.println("Login successful");
        }else {
            System.out.println("Login Unsuccessful");
        }
    }

}
