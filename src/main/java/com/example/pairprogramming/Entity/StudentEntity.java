package com.example.pairprogramming.Entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "student")
@Data   // <- sangat penting!
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "fullname", nullable = false,unique = false)
    private String fullname;
    @Column(name = "nim", nullable = false,unique = true)
    private String nim;
    @Column(name = "address", nullable = false,unique = false)
    private String address;
    @Column(name = "dob", nullable = false,unique = false)
    private String dob;
    public void setDob(LocalDate dob) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDob'");
    }
}
