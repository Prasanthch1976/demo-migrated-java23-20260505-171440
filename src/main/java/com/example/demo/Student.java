package com.example.demo;

/**
 * Migrated to Java 23 by Java Migration Accelerator
 * Original location: Student.java
 * Package: com.example.demo
 */


import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;

    // getters & setters
}