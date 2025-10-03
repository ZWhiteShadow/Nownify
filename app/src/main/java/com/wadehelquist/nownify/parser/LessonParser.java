package com.wadehelquist.nownify.parser;

import com.wadehelquist.nownify.entity.Lesson;
import com.wadehelquist.nownify.entity.Sentence;
import com.wadehelquist.nownify.service.SentencePairService;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class LessonParser {
    private final Lesson targetLesson;

    public LessonParser(Lesson lesson) {
        this.targetLesson = lesson;
    }

    public void parseLessonFromJson(String jsonResponse) throws JSONException {
        // Parse lesson metadata
        JSONObject lessonJson = new JSONObject(jsonResponse);
        String title = lessonJson.getString("lesson_title");
        String description = lessonJson.getString("lesson_description");
        double difficultyLevel = lessonJson.getDouble("difficulty_level");

        // Set lesson metadata
        targetLesson.setTitle(title);
        targetLesson.setDescription(description);
        targetLesson.setDifficultyLevel(difficultyLevel);

        // Parse conversations
        JSONArray conversations = lessonJson.getJSONArray("conversations");
        for (int i = 0; i < conversations.length(); i++) {
            JSONObject conversation = conversations.getJSONObject(i);

            // Create a new sentence for this conversation
            targetLesson.createAndAddSentence();
            Sentence newSentence = targetLesson.getSentenceAtIndex(targetLesson.getSentenceListSize() - 1);

            // Parse word pairs directly from JSON
            JSONArray wordPairs = conversation.getJSONArray("word_pairs");
            for (int j = 0; j < wordPairs.length(); j++) {
                JSONObject pair = wordPairs.getJSONObject(j);
                String english = pair.getString("english");
                String spanish = pair.getString("spanish");

                // Add vocab pair directly to sentence
                newSentence.addVocab(english, spanish);
            }
        }
    }
}