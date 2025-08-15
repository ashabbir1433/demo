package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class TestController {
   //add a sample rest endpoint

   @GetMapping("hello")
   public String getMethodName() {
       return new String("hello");
   }
   
   public void test(){

   }

}
