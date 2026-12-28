package com.example.springbootdemo.service;

import com.example.springbootdemo.client.JsonPlaceHolderPostsClient;
import com.example.springbootdemo.dto.JsonPlaceHolderpostsResponsedto;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JsonPlaceHolderPostsService {

    private JsonPlaceHolderPostsClient jsonPlaceHolderPostsClient;

    public JsonPlaceHolderPostsService(JsonPlaceHolderPostsClient jsonPlaceHolderPostsClient){
        this.jsonPlaceHolderPostsClient=jsonPlaceHolderPostsClient;

    }
    public void getAllPosts(Integer userId){
         jsonPlaceHolderPostsClient.getallPosts(userId);
    }



}
