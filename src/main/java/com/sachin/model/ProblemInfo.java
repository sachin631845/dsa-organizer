package com.sachin.model;

public class ProblemInfo {

    private final String number;
    private final String slug;

    public ProblemInfo(String number, String slug) {
        this.number = number;
        this.slug = slug;
    }

    public String getNumber() {
        return number;
    }

    public String getSlug() {
        return slug;
    }
}