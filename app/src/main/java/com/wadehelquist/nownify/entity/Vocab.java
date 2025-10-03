
package com.wadehelquist.nownify.entity;

public class Vocab {
    // Core fields
    private String englishVocab;
    private String spanishVocab;

    // New fields for difficulty system

    private boolean isSaved;
    private String originalDifficultyLevel;
    private String originalEmoji;

    // Updated constructor
    public Vocab(String englishVocab, String spanishVocab) {
        this.englishVocab = englishVocab;
        this.spanishVocab = spanishVocab;
    }

    // Getters and setters
    public String getEnglishVocab() {
        return englishVocab;
    }

    public void setEnglishVocab(String englishVocab) {
        this.englishVocab = englishVocab;
    }

    public String getSpanishVocab() {
        return spanishVocab;
    }

    public void setSpanishVocab(String spanishVocab) {
        this.spanishVocab = spanishVocab;
    }

    public boolean getSaved() {
        return isSaved;
    }

    public void setSaved(boolean isSaved) {
        this.isSaved = isSaved;
    }

    public String getOriginalDifficultyLevel() {
        return originalDifficultyLevel;
    }

    public void setOriginalDifficultyLevel(String originalDifficultyLevel) {
        this.originalDifficultyLevel = originalDifficultyLevel;
    }

    public String getOriginalEmoji() {
        return originalEmoji;
    }

    public void setOriginalEmoji(String originalEmoji) {
        this.originalEmoji = originalEmoji;
    }

}
