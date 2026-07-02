package com.sachin.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sachin.dto.LeetCodeResponse;
import com.sachin.dto.TopicTag;
import com.sachin.model.Problem;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class TopicFetcher {

    public static Problem fetchProblem(String slug) throws IOException, InterruptedException {

        String body = """
        {
          "query":"query getQuestionDetail($titleSlug: String!) { question(titleSlug: $titleSlug) { title difficulty topicTags { name } } }",
          "variables":{
             "titleSlug":"%s"
          }
        }
        """.formatted(slug);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://leetcode.com/graphql"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();

        LeetCodeResponse leetCodeResponse =
                mapper.readValue(response.body(), LeetCodeResponse.class);

        List<String> topics = leetCodeResponse.data.question.topicTags
                .stream()
                .map(TopicTag::getName)
                .toList();

        return new Problem(
                leetCodeResponse.data.question.title,
                leetCodeResponse.data.question.difficulty,
                topics
        );
    }
}