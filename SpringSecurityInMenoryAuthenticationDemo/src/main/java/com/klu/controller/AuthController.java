package com.klu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {
  @GetMapping("/")
  public String home() {
    return "Welcome  to home";
  }
  @GetMapping("/admin")
  public String admin() {
    return "Welcome to admin home page";
    
  }
  @GetMapping("/user")
  public String user() {
    return "Welcome to user home page";
  }

}