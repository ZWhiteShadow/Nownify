package com.wadehelquist.nownify.parser;

import android.util.Log;

import com.wadehelquist.nownify.entity.Sentence;

import java.util.List;

public class SentenceParser {
    public void parseVocabPairs(String[] originalWords, List<String> translatedWords, Sentence targetSentence) {
        for (int index = 0; index < originalWords.length; index++) {
            String word = originalWords[index];
            String translatedWord = translatedWords.get(index);
            Log.d("DEBUG", "Adding vocab: " + word + " -> " + translatedWord);
            targetSentence.addVocab(word, translatedWord);
        }
        Log.d("DEBUG", "All vocabulary added successfully!");
    }
}
