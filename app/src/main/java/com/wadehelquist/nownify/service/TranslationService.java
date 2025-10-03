package com.wadehelquist.nownify.service;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.wadehelquist.nownify.entity.Lesson;
import com.wadehelquist.nownify.entity.Sentence;
import com.wadehelquist.nownify.parser.SentenceParser;

import java.util.Arrays;



public class TranslationService {

    private final Handler handler = new Handler(Looper.getMainLooper());
    public void translateArray(String[] words, Lesson targetLesson) {


        // Create translate object on main thread
        FirebaseService firebaseService = new FirebaseService();
        Log.d("DEBUG", "Created translate object, starting translation...");

        // Call Firebase on main thread
        firebaseService.translateArray(Arrays.asList(words), "es");

        // Create local references
        final String[] finalWords = words;
        final FirebaseService finalFirebaseService = firebaseService;
        final Handler finalHandler = this.handler;
        final Lesson finalLesson = targetLesson;

        Runnable checkTranslation = new Runnable() {
            @Override
            public void run() {
                Log.d("DEBUG", "Runnable started - checking translation...");

                try {
                    if (finalFirebaseService.getLatestTranslationList() != null) {
                        Log.d("DEBUG", "Translation completed: " + finalFirebaseService.getLatestTranslationList());

                        // Create a NEW sentence for this conversation
                        finalLesson.createAndAddSentence();
                        //get the last sentence
                        int endOfSentenceIndex = finalLesson.getSentenceListSize() - 1;
                        //add it to the lesson
                        Sentence newSentence = finalLesson.getSentenceAtIndex(endOfSentenceIndex);

                        // Parse the translation result
                        SentenceParser sentenceParser = new SentenceParser();
                        sentenceParser.parseVocabPairs(finalWords, finalFirebaseService.getLatestTranslationList(), newSentence);
                    } else {
                        Log.d("DEBUG", "Still waiting for translation...");
                        finalHandler.postDelayed(this, 1000L);
                    }
                } catch (Exception e) {
                    Log.e("DEBUG", "Error in Runnable: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        };
        // Start checking after 1 second
        finalHandler.postDelayed(checkTranslation, 1000L);
    }
}
