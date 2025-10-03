package com.wadehelquist.nownify;

public class Synonym {

    private String englishSynonym;
    private String spanishSynonym;

    // Constructor

    public Synonym(String englishSynonym, String spanishSynonym) {
        this.englishSynonym = englishSynonym;
        this.spanishSynonym = spanishSynonym;
    }

    // Getters and setters

    public String getEnglishSynonym() {
        return englishSynonym;
    }

    public void setEnglishSynonym(String englishSynonym) {
        this.englishSynonym = englishSynonym;
    }

    public String getSpanishSynonym() {
        return spanishSynonym;
    }

    public void setSpanishSynonym(String spanishSynonym) {
        this.spanishSynonym = spanishSynonym;
    }

}
