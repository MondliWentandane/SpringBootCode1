package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {


    public String hello(){
       return "Sawubona Mkabhuti Mondli";
    }

    // Bellow we are indicating the endpoints that can be used if someone types our URL in a browser.
    @GetMapping("listOfPeople")
    public String listOfPeople(){
        return "Mondli \n Nkosi \n Anele \n Sisi \n Yamkela";
    }

    // Note that you do not need to make the mapping name same as the name of the method course we always map the
    // function with GetMapping on top of it.
    @GetMapping("getNumbers")
    public String listOfNumbers(){
        return "1, 2, 3, 4, 5, 6, 7, 8, 9, 10";
    }


}
