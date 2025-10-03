package com.wadehelquist.nownify.generator;

import android.util.Log;

import com.wadehelquist.nownify.entity.Lesson;
import com.wadehelquist.nownify.service.SentencePairService;
import com.wadehelquist.nownify.service.FirebaseService;

public class LessonGenerator {
    public String completeLessonBuilder(Integer level, String conversationalSetting, Integer themeCategory, Integer themeTopic, Lesson targetLesson) {
        Log.d("LessonGen", "completeLessonBuilder started");
        Log.d("LessonGen", "level=" + level + ", setting=" + conversationalSetting + ", themeCategory=" + themeCategory + ", themeTopic=" + themeTopic);

        try {
            FirebaseService firebase = new FirebaseService();
            Log.d("LessonGen", "FirebaseService created");

            PromptGenerator promptGenerator = new PromptGenerator();
            Log.d("LessonGen", "PromptGenerator created");

            String prompt = promptGenerator.createLessonPrompt(level, conversationalSetting, themeCategory, themeTopic);
            Log.d("LessonGen", "Prompt created, len=" + prompt.length());
            // Only show up to the first 200 characters of the prompt
            Log.d("LessonGen", "Prompt: " + prompt.substring(0, Math.min(200, prompt.length())) + "...");

            Log.d("LessonGen", "Calling getJsonFromOpenAI");
            firebase.getJsonFromOpenAI(prompt);
            Log.d("LessonGen", "Firebase call done");

            Log.d("LessonGen", "completeLessonBuilder finished");
            Log.d("LessonGen", "Returning prompt: " + prompt);

            Log.d("LessonGen", "Creating SentencePairService");
            SentencePairService wordBuilder = new SentencePairService(targetLesson);
            Log.d("LessonGen", "SentencePairService created");

            Log.d("LessonGen", "Calling translateBreakdownConvertSentences");
            wordBuilder.translateBreakdownConvertSentences(conversationalSetting);
            Log.d("LessonGen", "translateBreakdownConvertSentences done");

            return prompt;
        } catch (Exception e) {
            Log.e("LessonGen", "Error in completeLessonBuilder: " + e.getMessage());
            e.printStackTrace();
            return "Error occurred";
        }
    }
}