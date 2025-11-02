package com.real.matcher;


public class Person {
    private int movieId;
    private String name;
    private String role;

    public Person(int movieId, String name, String role) {
        this.movieId = movieId;
        this.name = name;
        this.role = role;
    }

    // Getters and setters
    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
    @Override
    public String toString() {
        return "Person{" +
                "movieId=" + movieId +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}