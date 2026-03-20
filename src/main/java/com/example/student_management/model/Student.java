package com.example.student_management.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;

    @Column(length = 25)
    private String name;

    @Column(length = 2)
    private String standard;

    @Column(length = 1)
    private String section;

    @Column(length = 10)
    private String city;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStandard() {
        return standard;
    }

    public void setStandard(String standard) {
        this.standard = standard;
    }

    public  String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public  String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
