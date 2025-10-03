package com.wadehelquist.nownify.entity;

import android.os.Looper;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import android.os.Handler;

public class Sentence {

    private int vocabIndex;
    private ArrayList<Vocab> vocabList = new ArrayList<>();

    private final Handler handler = new Handler(Looper.getMainLooper());

    public int getVocabListSize() {
        try {
            return this.vocabList.size();
        } catch (NullPointerException e) {
            return 1;
        }
    }

    public Vocab getVocabAtIndex(int index) {
        try {
            return this.vocabList.get(index);
        } catch (NullPointerException e) {
            return null;
        }
    }

    public int getVocabIndex() {
        return this.vocabIndex;
    }

    // VOCAB//

    // SAVED LOCATION
    public int displayVocabIndex() {
        try {
            return this.getVocabIndex() + 1;
        } catch (NullPointerException e) {
            return 1;
        }
    }

    // TOTAL SAVED
    public int displayVocabSize() {
        try {
            return this.getVocabListSize();
        } catch (NullPointerException e) {
            return 1;
        }
    }

    // DELETE
    public void removeVocab(List<Vocab> vocabList, int index) {
        vocabList.remove(index);
    }

    // // Create a lesson with level and topic
    // Lesson lesson = new Lesson(3, "Food & Dining");

    // // Create a theme
    // String theme = "A conversation at a restaurant";

    public void addVocab(String english, String spanish) {
        Vocab vocab = new Vocab(english, spanish);
        vocabList.add(vocab);
        Log.d("DEBUG", "Vocab added. Total vocab count: " + vocabList.size());
    }

    public void initializeFoodVocabList() {
        addVocab("Burger", "Hamburguesa");
        addVocab("Salad", "Ensalada");
        addVocab("Steak", "Filete");
        addVocab("Ice Cream", "Helado");
    }

    public Vocab getVocabList() {
        return this.vocabList.get(vocabIndex);
    }

    public void setVocabIndex(int index) {
        this.vocabIndex = index;
    }
}
