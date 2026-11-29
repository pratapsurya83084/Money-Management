package com.monenyManager.moneyManager.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/status","/health","/"})
public class HomeController {

    @GetMapping
    public  String Home(){
        return "Application is Running...";
    }
}
