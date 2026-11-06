package com.colabdocs.collaborative_docs.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api")
public class HelloController {


    @GetMapping("/hello")
    public String welcome() {
        return "Welcome to Collaborative Docs!.";
    }
    
}