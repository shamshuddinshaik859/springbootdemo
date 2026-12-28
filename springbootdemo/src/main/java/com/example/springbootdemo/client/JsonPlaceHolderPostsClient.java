package com.example.springbootdemo.client;

import com.example.springbootdemo.configs.RestClientConfig;
import com.example.springbootdemo.dto.JsonPlaceHolderpostsResponsedto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.List;
@Component
public class JsonPlaceHolderPostsClient {
    private RestClient restClient;
    public JsonPlaceHolderPostsClient(RestClient restClient){
        this.restClient=restClient;
    }
    //In Below method userid is query parameter and setted as optional in controller ....so if not provided it will be null value only...
    public List<JsonPlaceHolderpostsResponsedto> getallPosts(Integer userid){
        if(userid!=null){
         List<JsonPlaceHolderpostsResponsedto>   posts=
                 restClient.
                         get()
                         .uri("/posts")
                         .retrieve()
                         .body(new ParameterizedTypeReference<List<JsonPlaceHolderpostsResponsedto>>() {});

            posts =  posts.stream().filter(p -> userid.equals(p.getUserId()))
                        .toList();
            System.out.println("final size is " + posts.size());
            for (JsonPlaceHolderpostsResponsedto post : posts) {
                System.out.println("*******");
                System.out.println("user id " + post.getUserId() + " | " + "id " + post.getId() + " | " + "title " + post.getTitle() + " | " + "body " + post.getBody());
                System.out.println("*******");
            }
                return posts;
        }
        else {
            List<JsonPlaceHolderpostsResponsedto> posts =
                    restClient
                            .get()
                            .uri("/posts")
                            .retrieve()
                            .body(new ParameterizedTypeReference<List<JsonPlaceHolderpostsResponsedto>>() {
                            });
            for (JsonPlaceHolderpostsResponsedto post : posts) {
                System.out.println("*******");
                System.out.println("user id " + post.getUserId() + " | " + "id " + post.getId() + " | " + "title " + post.getTitle() + " | " + "body " + post.getBody());
                System.out.println("*******");
            }
            System.out.println("final size is " + posts.size());
            return posts;
        }
    }
}
