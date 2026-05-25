package com.example.sprint2.model;

public class QuestionsTopic {
    private String id;
    private String topicName;
    private int iconResId;
    private String description;

    public QuestionsTopic(String id, String topicName, int iconResId, String description) {
        this.id = id;
        this.topicName = topicName;
        this.iconResId = iconResId;
        this.description = description;
    }

    public String getId() { return id; }
    public String getTopicName() { return topicName; }
    public int getIconResId() { return iconResId; }
    public String getDescription() { return description; }
}