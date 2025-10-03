package com.wadehelquist.nownify.entity;
import android.util.Log;

import com.wadehelquist.nownify.generator.LessonGenerator;
import com.wadehelquist.nownify.DifficultyCalculator;

import java.util.List;
import java.util.ArrayList;

public class Lesson {

    private int currentSentenceIndex;

    private ArrayList<Sentence> sentenceList = new ArrayList<>();

    //Lesson Title
    private String lessonTitle;
    private String lessonDescription;
    private double difficultyLevel;


    public Lesson() {
        createAndAddSentence();
        Sentence sentence0 = getSentenceAtIndex(0);
        sentence0.initializeFoodVocabList();
    }

    // Test method for development/testing
    public void testLessonGeneration() {
        Log.d("TEST", "=== Starting lesson generation test ===");

        new Thread(() -> {
            try {
                Log.d("TEST", "Background thread started");

                Lesson currentLesson = this;
                Log.d("TEST", "Got sentence0");

                LessonGenerator lessonGenerator = new LessonGenerator();
                Log.d("TEST", "Created CompleteLessonParser");

                Log.d("TEST", "About to call completeLessonBuilder...");
                String result = lessonGenerator.completeLessonBuilder(3, "Talking about the possibility of AI taking over the world", 8, 8, currentLesson);
                Log.d("TEST", "completeLessonBuilder returned: " + result);

                Log.d("TEST", "Complete lesson builder result: " + result);
                Log.d("TEST", "=== Lesson generation test completed ===");

                // Keep thread alive
                Log.d("TEST", "Background thread staying alive...");
                Thread.sleep(30000); // 30 seconds

            } catch (Exception e) {
                Log.e("TEST", "Error in testLessonGeneration: " + e.getMessage(), e);
            }
        }).start();

        Log.d("TEST", "Main thread continuing - app should stay alive");
    }
    public void setCurrentSentenceIndex(int index){
        this.currentSentenceIndex = index;

    }
    public int getSentenceListSize(){
        return sentenceList.size();
    }

    public void addSentence(Sentence sentence){
        sentenceList.add(sentence);
    }

    public Sentence getCurrentSentence(){
        return sentenceList.get(this.currentSentenceIndex);
    }

    public Sentence getSentenceAtIndex(int index){
        return sentenceList.get(index);
    }

    public int getCurrentSentenceIndex(){
        return this.currentSentenceIndex;
    }

    public void createAndAddSentence(){
        Sentence sentence = new Sentence();
        sentenceList.add(sentence);
    }


    //TOTAL SAVED
    public int displaySentenceSize(Lesson lesson) {
        try {
            return lesson.getSentenceListSize();
        }catch(NullPointerException e){
            return 1;
        }
    }

    //DELETE
    public void removeSentence(List<Sentence> sentenceList, int index) {
        sentenceList.remove(index);
    }

    //Sentence//

    //SAVED LOCATION
    public int displaySentenceIndex(Lesson lesson) {
        try {
            return lesson.getCurrentSentenceIndex();
        }catch(NullPointerException e){
            return 1;
        }
    }
    //SenenceListSize
    public int sentenceListSize(Sentence sentence) {
        try {
            return sentence.getVocabListSize();
        }catch(NullPointerException e){
            return 1;
        }
    }

    //From Lesson Builder
    public void setLessonTitle(String title) {
        this.lessonTitle = title;
    }

    public String getLessonTitle() {
        return lessonTitle;
    }

    public void setLessonDescription(String description) {
        this.lessonDescription = description;
    }

    public void setDifficultyLevel(double level) {
        this.difficultyLevel = level;
    }
    
    public double getDifficultyLevel() {
        return this.difficultyLevel;
    }
    
    /**
     * Get the difficulty level formatted with emoji (e.g., "4.2🚗")
     * @return Formatted difficulty string
     */
    public String getDifficultyDisplay() {
        DifficultyCalculator calculator = new DifficultyCalculator();
        return calculator.getDisplayString(this.difficultyLevel);
    }

    public void setTitle(String title) {
        this.lessonTitle = title;
    }
    public void setDescription(String description) {
        this.lessonDescription = description;
    }

}

