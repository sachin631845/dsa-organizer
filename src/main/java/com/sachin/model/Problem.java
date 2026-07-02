
package com.sachin.model;
import com.sachin.util.TopicMapper;

import java.util.List;

public class Problem {

    private String title;
    private String difficulty;
    private List<String> topics;

    public Problem(String title, String difficulty, List<String> topics) {
        this.title = title;
        this.difficulty = difficulty;
        this.topics = topics;
    }

    public String getTitle() {
        return title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public List<String> getTopics() {
        return topics;
    }

    public String getPrimaryTopic() {
        if (topics == null || topics.isEmpty())
            return "Misc";

        return TopicMapper.map(topics.get(0));
    }
}