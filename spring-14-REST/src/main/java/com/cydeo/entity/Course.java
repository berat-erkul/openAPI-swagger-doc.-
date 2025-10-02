package com.cydeo.entity;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String category;
    private int rating;
    private String description;
}
