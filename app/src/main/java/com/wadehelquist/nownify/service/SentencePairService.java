package com.wadehelquist.nownify.service;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.wadehelquist.nownify.entity.Lesson;

import java.util.Arrays;

public class SentencePairService {
    private final Handler handler;
    private final Lesson targetLesson;

    public SentencePairService(Lesson lesson) {
        this.handler = new Handler(Looper.getMainLooper());
        this.targetLesson = lesson;
    }

    // Translate breakdown to english sentences
    // Split the sentence into words and translate each word
    // Add the translated words to the vocab list for the sentence
    // https://stackoverflow.com/questions/72551423/what-is-the-difference-between-new-handlerlooper-getmainlooper-postdelayed
    public void translateBreakdownConvertSentences(String conversationContext) {
        Log.d("DEBUG", "=== Starting conversation context mini lesson ===");
        Log.d("DEBUG", "Input context: " + conversationContext);

        String[] words = conversationContext.split(" ");
        Log.d("DEBUG", "Split words: " + Arrays.toString(words));
        Log.d("DEBUG", "Number of words: " + words.length);
        TranslationService translationService = new TranslationService();
        translationService.translateArray(words, targetLesson);
    }
}
