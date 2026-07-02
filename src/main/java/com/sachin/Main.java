package com.sachin;

import com.sachin.api.TopicFetcher;

public class Main {

    public static void main(String[] args) throws Exception {

        String response =
                TopicFetcher.fetchProblem("spiral-matrix");

        System.out.println(response);

    }
}