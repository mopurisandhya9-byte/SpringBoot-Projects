package com.example.demo.StudentController;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/Student")
public class StudentController {
    @GetMapping("/details")
    public String getMethodName() {
        return "Name:Sandhya, RollNo:3074, Department: AI&DS";
    }

    @GetMapping("/name")
    public String getMethodName1() {
        return "Sandhay";
    }

    @GetMapping("/department")
    public String getMethodName2() {
        return "AI&DS";
    }

    @GetMapping("/")
    public String getMethodName3() {
        return "Sandhya, 3074, AI&DS";
    }

}