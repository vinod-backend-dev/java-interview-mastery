package com.vinod.interview.model;

import java.util.List;



public record Employee(
        int id,
        String name,
        int age,
        String department,
        double salary,
        List<String> skills )  {
    @Override
    public int id() {
        return id;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public int age() {
        return age;
    }

    @Override
    public String department() {
        return department;
    }

    @Override
    public double salary() {
        return salary;
    }

    @Override
    public List<String> skills() {
        return skills;
    }
}