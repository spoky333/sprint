package com.example.sprint2.model;

public class UserProfile {
    public String email;
    public int xp;
    public int level;
    public int streak;

    public UserProfile() {}

    public UserProfile(String email, int xp, int level, int streak) {
        this.email = email;
        this.xp = xp;
        this.level = level;
        this.streak = streak;
    }
}