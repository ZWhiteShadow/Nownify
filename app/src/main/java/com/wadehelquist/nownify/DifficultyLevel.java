package com.wadehelquist.nownify;

public class DifficultyLevel {
    private String level;
    private String emoji;
    private String name;
    private String description;
    
    public DifficultyLevel(String level, String emoji, String name, String description) {
        this.level = level;
        this.emoji = emoji;
        this.name = name;
        this.description = description;
    }
    
    // Getters
    public String getLevel() {
        return level;
    }
    
    public String getEmoji() {
        return emoji;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    // Setters
    public void setLevel(String level) {
        this.level = level;
    }
    
    public void setEmoji(String emoji) {
        this.emoji = emoji;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    @Override
    public String toString() {
        return level + emoji + " " + name;
    }
}

