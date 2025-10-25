package com.example.studentmanager.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String surname;
    private  Integer age;
    private String email;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "university")
    private University university;

}
