package com.example.springbootdemo.controller;

import com.example.springbootdemo.service.JsonPlaceHolderPostsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private JsonPlaceHolderPostsService jsonPlaceHolderPostsService;

    public HelloController(JsonPlaceHolderPostsService jsonPlaceHolderPostsService){
        this.jsonPlaceHolderPostsService=jsonPlaceHolderPostsService;
    }

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello from IntelliJ , Welcome to programming !!";
    }
    @GetMapping("/poststest")
    public void postsTest(@RequestParam(required = false)Integer userId){
        jsonPlaceHolderPostsService.getAllPosts(userId);
    }
}
