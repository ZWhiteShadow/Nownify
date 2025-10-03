package com.wadehelquist.nownify.util;

public class JsonUtil {

    public String jsonExtractor(String prompt) {
        //https://stackoverflow.com/questions/40910779/how-to-remove-all-characters-before-a-specific-character-in-java
        //check for { and remove all characters after before it
        String newPrompt;
        try {
            newPrompt = prompt.substring(prompt.indexOf("{"));
        } catch (Exception e) {
            return null;
        }
        newPrompt = newPrompt.trim();
        // https://stackoverflow.com/questions/10828313/remove-string-after-last-occurrence-of-a-character
        // Check for } and remove all characters after it
        String finalPrompt;
        try {
            int endIndex = newPrompt.lastIndexOf("}");
            if (endIndex != -1) {
                finalPrompt = newPrompt.substring(0, endIndex + 1);
                if (finalPrompt.equals("{}") || finalPrompt.equals("{ }")) {
                    return null;
                } else {
                    return finalPrompt;
                }
            } else {
                return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public int[] fieldsAvailable(String prompt, String[] fields){
        //https://stackoverflow.com/questions/275944/how-do-i-count-the-number-of-occurrences-of-a-char-in-a-string
        //count the number of occurrences of the lookup string in the prompt
        //Commented out fields are not required by the prompt

        int[] fieldsList = new int[fields.length];
        for (int i = 0; i < fields.length; i++) {
            fieldsList[i] = (prompt.length() - prompt.replace(fields[i], "").length()) / fields[i].length();
        }
        return fieldsList;
    }

    public String promptValidator(String prompt, String[] validationFields){
        //https://stackoverflow.com/questions/275944/how-do-i-count-the-number-of-occurrences-of-a-char-in-a-string
        //count the number of occurrences of the lookup string in the prompt
        //Commented out fields are not required by the prompt
        for (String validationField : validationFields) {
            if (((prompt.length() - prompt.replace(validationField, "").length()) / validationField.length()) == 0) {
                return null;
            } else {
                return prompt;
            }
        }
        return null;
    }
}
