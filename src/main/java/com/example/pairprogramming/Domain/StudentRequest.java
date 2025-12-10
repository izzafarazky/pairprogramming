package com.example.pairprogramming.Domain;

import java.time.LocalDate;

import lombok.Data;

@Data
public class StudentRequest {
    private String fullname;
    private String nim;
    private String address;
    private LocalDate dob;
}
