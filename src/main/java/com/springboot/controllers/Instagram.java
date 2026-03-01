package com.springboot.controllers;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class Instagram {

    @GetMapping("/user")
    public ResponseEntity<?> getUserDetails() throws InterruptedException {

        Map<String,String> userDetails = new HashMap<String,String>();
        userDetails.put("name","anuj");
        userDetails.put("id","anuj19199");
        Thread.sleep(3000);
        return ResponseEntity.status(200).body(userDetails);
    }
    @GetMapping("/like/{id}")
    public ResponseEntity<?> getLikes(@PathVariable("id") String id) throws InterruptedException {

        Map<String,String> likes = new HashMap<String,String>();
        likes.put("id","anuj19199");
        likes.put("total_likes","15");

        Thread.sleep(4000);
        return ResponseEntity.status(200).body(likes);
    }
}
