package com.wadehelquist.nownify.generator;

import android.util.Log;

public class PromptGenerator {

    // All fields for conversational content
    private final String[] allFields = {
        "lesson_title:",
        "lesson_description:",
        "difficulty_level:", 
        "learning_objectives:",
        "original_topic_altered:", 
        "conversations:",
        "conversation_title:",
        "conversation_context:", 
        "conversation_exchanges:",
        "speaker_name:",
        "spanish_text:",
        "english_text:",
        "word_by_word_breakdown:",
        "spanish_word:",
        "english_translation:",
        "difficulty_rating:", 
        "part_of_speech:", 
        "synonyms:", 
        "antonyms:", 
        "exchange_difficulty:",
        "quiz_question:",
        "question_type:", 
        "question_text:",
        "options:", 
        "correct_answer_index:",
        "explanation:",
        "conversation_difficulty:",
        "practice_scenarios:" 
    };

    // Validation fields (subset of allFields)
    private final String[] validationFields = {
        "lesson_title:",
        "lesson_description:",
        "learning_objectives:",
        "conversations:",
        "conversation_title:",
        "conversation_exchanges:",
        "speaker_name:",
        "spanish_text:",
        "english_text:",
        "word_by_word_breakdown:",
        "spanish_word:",
        "english_translation:"
    };

    public String createLessonPrompt(Integer level, String conversationalSetting, Integer themeCategory, Integer themeTopic ) {
        Log.d("TEST", "=== Starting createLessonPrompt ===");

        String[][] storyTheme = { // use storyTheme[themeCategory][themeTopic]
            {"💬 General Conversation", //0-0
                    "💬 General conversation topics", // 0-1
                    "👋 Meeting someone new and chatting", // 0-2
                    "🗣️ Having casual everyday conversations", //0-3
                    "☀️ Chatting about today's weather", //0-4
                    "🤝 Getting to know a new friend", //0-5
                    "💭 Sharing your thoughts and opinions", //0-6
                    "📞 Talking on the phone", //0-7
                    "🎯 Making plans to hang out"},  //0-8

            {"👨‍👩‍👧‍👦 Family & Friends", //1-0
                    "👨‍👩‍👧‍👦 General family and friends topics", //1-1
                    "👪 Talking about your family", //1-2
                    "💕 Discussing your relationships", //1-3
                    "👶 Chatting about kids and parenting", //1-4
                    "🎂 Talking about birthdays and holidays", //1-5
                    "👵 Conversations with grandparents", //1-6
                    "🎉 Discussing family get-togethers", //1-7
                    "💔 Talking through family issues"}, //1-8

            {"🍔 Food & Dining", //2-0
                    "🍔 General food and dining topics", //2-1
                    "🍽️ Ordering food at a restaurant", //2-2
                    "🥘 Talking about favorite dishes", //2-3
                    "🛒 Chatting while grocery shopping", //2-4
                    "👨‍🍳 Discussing cooking at home", //2-5
                    "🍕 Ordering takeout food", //2-6
                    "🥗 Talking about food preferences", //2-7
                    "🍷 Conversations during special meals"}, //2-8

            {"🏡 Home & Household", //3-0
                    "🏡 General home and household topics", //3-1
                    "🏘️ Describing where you live", //3-2
                    "🧹 Talking about daily chores", //3-3
                    "💰 Discussing rent and bills", //3-4
                    "🔧 Chatting about home repairs", //3-5
                    "🛏️ Talking about decorating your home", //3-6
                    "🏡 Discussing moving to a new place", //3-7
                    "🌱 Conversations about gardening"}, //3-8

            {"🎨 Hobbies & Entertainment", //4-0
                    "🎨 General hobbies and entertainment topics", //4-1
                    "⚽ Talking about sports and teams", //4-2
                    "📺 Discussing favorite TV shows", //4-3
                    "🎵 Chatting about music you like", //4-4
                    "📱 Talking about social media", //4-5
                    "🎮 Discussing games and fun activities", //4-6
                    "📚 Conversations about books and learning", //4-7
                    "🖌️ Talking about creative hobbies"}, //4-8

            {"✈️ Travel & Transportation", //5-0
                    "✈️ General travel and transportation topics", //5-1
                    "🚗 Discussing your daily commute", //5-2
                    "🚌 Talking about public transportation", //5-3
                    "✈️ Chatting about vacation plans", //5-4
                    "🏨 Discussing hotels and places to stay", //5-5
                    "📸 Talking about tourist attractions", //5-6
                    "🎫 Making reservations and bookings", //5-7
                    "🗺️ Asking for and giving directions"}, //5-8

            {"💼 Work & Education", //6-0
                    "💼 General work and education topics", //6-1
                    "👨‍🔧 Talking about your daily work", //6-2
                    "📊 Discussing job responsibilities", //6-3
                    "🎓 Chatting about school and studies", //6-4
                    "🤵 Talking about job interviews", //6-5
                    "🏢 Having workplace conversations", //6-6
                    "📚 Discussing learning new skills", //6-7
                    "💰 Talking about salary and career goals"}, //6-8

            {"❤️ Health & Wellness", //7-0
                    "❤️ General health and wellness topics", //7-1
                    "😷 Talking about feeling sick", //7-2
                    "👩‍⚕️ Discussing doctor appointments", //7-3
                    "💊 Conversations at the pharmacy", //7-4
                    "💪 Chatting about exercise and health", //7-5
                    "🧘 Talking about stress and wellbeing", //7-6
                    "🥑 Discussing healthy eating", //7-7
                    "🏥 Conversations about healthcare"}, //7-8

            {"📱 Technology & Communication", //8-0
                    "📱 General technology and communication topics", //8-1
                    "📞 Talking about phones and texting", //8-2
                    "💻 Discussing internet and social media", //8-3
                    "📧 Chatting about emails and messages", //8-4
                    "🔧 Talking about tech problems", //8-5
                    "📺 Discussing streaming and entertainment", //8-6
                    "🛒 Conversations about online shopping", //8-7
                    "🤖 Talking about new technology"}, //8-8

            {"🎪 Culture & Society", //9-0
                    "🎪 General culture and society topics", //9-1
                    "🎭 Discussing local festivals", //9-2
                    "🏛️ Talking about history and traditions", //9-3
                    "🎨 Chatting about art and cultural events", //9-4
                    "🍽️ Discussing regional food and customs", //9-5
                    "🎵 Talking about traditional music", //9-6
                    "⛪ Conversations about beliefs", //9-7
                    "🌍 Discussing cultural differences"}, //9-8

            {"🚨 Emergencies & Problems", //10-0
                    "🚨 General emergencies and problems topics", //10-1
                    "🚑 Talking during medical emergencies", //10-2
                    "🚔 Reporting problems to authorities", //10-3
                    "🔧 Discussing technical problems", //10-4
                    "😰 Conversations during stressful times", //10-5
                    "🆘 Asking someone for help", //10-6
                    "💸 Talking about money problems", //10-7
                    "🌪️ Discussing emergencies and safety"}  //10-8
        };

        String[] sentenceLength = {
            "1-4", "3-6", "4-8", "5-10", "6-12", "8-15", "8-20+"
        };

        String[] grammarFocus = {
            "Use only present tense in conversational context. Focus on high-frequency conversational verbs (ser, estar, tener, llamarse, gustar). Include greetings, basic conversational questions, and simple statements about self and immediate needs.",
            "Use present tense of regular and common irregular verbs in conversational exchanges. Include basic conversational question words (¿qué?, ¿dónde?, ¿cuándo?), simple negation, and basic conversational patterns. Use 'hay' and simple conversational responses.",
            "Use simple past (preterite) for completed actions and 'ir a + infinitive' for near future in conversational exchanges. Include common time expressions and simple sequencing (primero, después). Practice short conversational exchanges about past and future plans.",
            "Use preterite and imperfect for past events in conversational context. Include present perfect for recent conversational experiences. Add polite conversational requests (conditional: me gustaría, ¿podrías?), basic subjunctive (espero que, es posible que), and conversational connectors (pero, entonces, porque).",
            "Use subjunctive for emotions and opinions in conversational exchanges (me alegra que, no creo que). Include complex conversational questions, indirect speech, and conversational fillers (bueno, pues, a ver). Practice giving advice and making suggestions in conversation.",
            "Use advanced subjunctive (hypotheticals, ojalá, si clauses) in conversational context. Include nuanced conversational opinions, hypothetical situations, and cultural references. Employ sophisticated conversational connectors and discourse markers.",
            "Use native-level conversational complexity: idiomatic expressions, regional variations, subtle humor, and advanced conversational strategies. Maintain natural conversational flow with varied sentence structures and register."
        };

        String[] vocabularyFocus = {
            "Use only the most essential conversational vocabulary: greetings, basic verbs, family terms, and immediate needs (hola, sí, no, me gusta, casa, agua). All vocabulary must be conversational.",
            "Use common conversational vocabulary including emotions, basic adjectives, and everyday activities that facilitate natural dialogue exchanges. All vocabulary must be conversational.",
            "Use expanded conversational vocabulary with descriptive language, time expressions, and topic-specific terms that enable meaningful dialogue development. All vocabulary must be conversational.",
            "Use intermediate conversational vocabulary including emotional expressions, opinions, and professional terms that support authentic dialogue scenarios. All vocabulary must be conversational.",
            "Use advanced conversational vocabulary with idiomatic expressions, cultural references, and specialized terms for sophisticated dialogue interactions. All vocabulary must be conversational.",
            "Use highly sophisticated conversational vocabulary with nuanced expressions, formal/informal registers, and complex concepts for near-native dialogue proficiency. All vocabulary must be conversational.",
            "Use native-level conversational vocabulary including regional variations, cultural idioms, technical terminology, and sophisticated expressions demonstrating complete dialogue mastery. All vocabulary must be conversational."
        };

        String[] dialogueStructure = {
            "Create simple 2-person conversational exchanges focusing on basic greetings, introductions, and immediate needs using present tense only.",
            "Develop 2-3 person conversational dialogues about daily activities, preferences, and simple descriptions using present tense and basic questions.",
            "Construct conversational dialogues involving past experiences and future plans with clear speaker transitions and natural conversational flow.",
            "Build multi-turn conversational dialogues with polite requests, suggestions, and opinions using varied tenses and conversational connectors.",
            "Create complex conversational dialogues with multiple speakers discussing experiences, plans, and hypothetical situations using diverse grammatical structures.",
            "Develop sophisticated conversational dialogues with emotional expressions, cultural discussions, and formal/informal register switches as contextually appropriate.",
            "Construct advanced conversational dialogues involving advice-giving, problem-solving, nuanced opinion exchanges, cultural references, hypothetical scenarios, and native-level conversational strategies."
        };

        int[] sentenceCount = {4-6, 4-6, 3-5, 3-5, 2-4, 2-4, 2-3};

        String[] avgLettersPerWord = {
            "Average letters per word in typical everyday Spanish conversational exchanges by level:",
            "Level 0: 0.0-3.75 letters/word (very basic, short conversational words)",
            "Level 1: 3.75-4.25 letters/word (simple, common conversational words)",
            "Level 2: 4.25-4.75 letters/word (expanded, everyday conversational vocabulary)",
            "Level 3: 4.75-5.25 letters/word (intermediate, daily conversational use)",
            "Level 4: 5.25-5.75 letters/word (advanced, idiomatic, still conversational)",
            "Level 5: 5.75-6.25 letters/word (sophisticated, nuanced, but relevant to daily conversational life)",
            "Level 6: 6.25-10+ letters/word (native-level, complex, but still found in average everyday conversations)"
        };

        // Assume learningLevels is defined elsewhere and not repeated here

        String task = "You are an expert Spanish language tutor creating *conversational* dialogue lessons for " + learningLevels[level] + ".\n\n"
            + "### TASK ###\n"
            + "Generate a " + sentenceCount[level] + "-sentence *conversational* dialogue using these inputs:\n"
            + "- Setting: " + conversationalSetting + "\n"
            + "- THEME: " + storyTheme[themeCategory][themeTopic] + " (CONVERSATIONAL ONLY)\n\n";

        String requirements =  "### REQUIREMENTS ###\n"
            + "1. **Dialogue Structure:** " + dialogueStructure[level] + "\n"
            + "2. **Sentence Length:** " + sentenceLength[level] + "\n"
            + "3. **Average letters per word:** " + avgLettersPerWord[level] 
            + " (You must stay as close to this average as possible in the Spanish conversational text. Choose words and phrasing to match the target range.)\n"
            + "4. **Grammar:** " + grammarFocus[level] + "\n"
            + "5. **Vocabulary:** " + vocabularyFocus[level] + "\n"
            + "6. **Speaker Labels:** Create descriptive `speaker_name` for each conversational turn\n"
            + "7. **Quiz:** Include comprehension questions with explanations (1 per sentence) that are conversational and " + learningLevels[level] + " appropriate\n"
            + "8. **Word Selection:** Every single word in the Spanish conversational text must be appropriate for this level. Do not use words above or below the range.\n"
            + "9. **Synonyms and Antonyms:** For each Spanish word, provide contextually appropriate conversational synonyms and antonyms when available. All synonyms and antonyms must also be conversational and appropriate for the level of the original word.\n"
            + "10. **Optional Fields:** If you cannot determine appropriate content for synonyms or antonyms, provide empty arrays []. For practice scenarios, provide at least 2 relevant conversational scenarios or an empty array if none are suitable.\n\n";


            output = ("### OUTPUT (JSON) ###\n" +
            "{\n" +
            "  \"lesson_title\": \"Brief conversational title\",\n" +
            "  \"lesson_description\": \"Description of the conversational lesson content\",\n" +
            "  \"learning_objectives\": [\"conversational objective1\", \"conversational objective2\"],\n" +
            "  \"original_topic_altered\": false,\n" +
            "  \"conversation_titles\": [\"Conversational title 1\", \"Conversational title 2\"],\n" +
            "  \"conversation_contexts\": [\"Conversational context description 1\", \"Conversational context description 2\"],\n" +
            "  \"speaker_names\": [\"Speaker 1\", \"Speaker 2\", \"Speaker 3\"],\n" +
            "  \"spanish_texts\": [\"Spanish text 1\", \"Spanish text 2\", \"Spanish text 3\"],\n" +
            "  \"english_texts\": [\"English text 1\", \"English text 2\", \"English text 3\"],\n" +
            "  \"spanish_words\": [\"word1\", \"word2\", \"word3\", \"word4\"],\n" +
            "  \"english_translations\": [\"translation1\", \"translation2\", \"translation3\", \"translation4\"],\n" +
            "  \"parts_of_speech\": [\"noun\", \"verb\", \"adjective\", \"adverb\"],\n" +
            "  \"synonyms\": [\"synonym1\", \"synonym2\", \"synonym3\", \"synonym4\"],\n" +
            "  \"antonyms\": [\"antonym1\", \"antonym2\", \"antonym3\", \"antonym4\"],\n" +
            "  \"quiz_question_types\": [\"multiple_choice\", \"true_false\", \"fill_blank\"],\n" +
            "  \"quiz_question_texts\": [\"Question 1\", \"Question 2\", \"Question 3\"],\n" +
            "  \"quiz_options\": [\"Option A\", \"Option B\", \"Option C\"],\n" +
            "  \"correct_answer_indices\": [0, 1, 2],\n" +
            "  \"quiz_explanations\": [\"Explanation 1\", \"Explanation 2\", \"Explanation 3\"],\n" +
            "  \"practice_scenarios\": [\"conversational scenario1\", \"conversational scenario2\"]\n" +
            "}")

        return task + requirements + output;
    }

    public String[] getAllFields() {
        return allFields;
    }
    public String[] getValidationFields() {
        return validationFields;
    }

}