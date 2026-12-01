package com.example.demo.StudentCotroller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/Student")

public class StudentId {
    @GetMapping("/Id/{id}")
    public int id(@PathVariable int id) {
        return id;
    }

}