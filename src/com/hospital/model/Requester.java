package com.hospital.model;

public class Requester {
    public enum Role { DOCTOR, SENIOR_PATIENT, JUNIOR_PATIENT }

    private String name;
    private Role role;
    private int age;

    public Requester(String name, Role role, int age) {
        this.name = name;
        this.role = role;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Role getRole() {
        return role;
    }

    public int getAge() {
        return age;
    }
}
