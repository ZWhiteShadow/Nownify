package com.wadehelquist.nownify.service;
import android.util.Log;
import com.google.firebase.functions.FirebaseFunctions;
import com.wadehelquist.nownify.util.JsonUtil;
import com.wadehelquist.nownify.generator.PromptGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FirebaseService {

    //works with firebase functions
    private FirebaseFunctions functions;
    //latestTranslation is the latest translation
    private List<String> latestTranslation;
    //latestLanguage is the latest language
    private String latestLanguage;

    private String latestJsonString;

    public void initializeFirebaseFunction() {
        functions = FirebaseFunctions.getInstance();
    }

    //Translates an array of strings to the target language
    public void translateArray(List<String> translateArray, String targetLanguage) {
        initializeFirebaseFunction();
        //This is a Callable function it is asynchronous it takes time to complete
        
        // Create the data object as a Map (not Arrays.asList) - Firebase expects Map format
        Map<String, Object> data = Map.of("textArray", translateArray, "language", targetLanguage);
        
        functions.getHttpsCallable("translateArray")
                //sends the array and target language to the function
                .call(data)
                //gets the result from the function
                // it is a listener that listen for the result
                //if successful it will run the code in the block
                .addOnSuccessListener(result -> {
                    //result is a list of strings - the translated array - we can save it for later
                    List<String> translatedArray = (List<String>) result.getData();
                    
                    //(Can't return in function due to async)
                    // Save it for later 
                    this.latestTranslation = new ArrayList<>(translatedArray);
                    // Save the target language for later 
                    this.latestLanguage = targetLanguage;
                    // Log the result
                    Log.d("TEST", "Saved translation: " + latestTranslation);
                })
                //if there is an error log it
                .addOnFailureListener(e -> {
                // Handle the error
                Log.e("TEST", "Translation failed: " + e.getMessage());
        });


    }

    // Get json from OpenAI
    public void getJsonFromOpenAI(String prompt) {
        // Initialize the Firebase Functions instance
        initializeFirebaseFunction();

        // Create the data object using Map because Firebase Cloud Functions requires
        // parameters to be passed as a Map<String, Object> when calling .call(data)
        Map<String, Object> data = Map.of("prompt", prompt);
        // Then chain the function call properly
        functions.getHttpsCallable("getJsonFromOpenAI")
                // Call the function
                .call(data)
                // Add a success listener
                .addOnSuccessListener(result -> {
                    //result is a string response
                    String responseString = ((HashMap<String, Object>) result.getData()).get("json").toString();

                    // Log the full response to see the complete structure
                    Log.d("API_RESPONSE", "Full API Response:");
                    Log.d("API_RESPONSE", responseString);

                    // Also log the length to see how big it is
                    Log.d("API_RESPONSE", "Response length: " + responseString.length() + " characters");

                    //(Can't return in function due to async)
                    // Save it for later
                    this.latestJsonString = responseString;
                    if (latestJsonString == null) {
                        return;
                    }
                    // Parse the JSON response
                    JsonUtil jsonUtil = new JsonUtil();
                    this.latestJsonString = jsonUtil.jsonExtractor(latestJsonString);
                    PromptGenerator promptbuilder = new PromptGenerator();
                    this.latestJsonString = jsonUtil.promptValidator(latestJsonString, promptbuilder.getValidationFields());

                    // Log the result
                    Log.d("TEST", "Saved json: " + responseString);
                })
                // Add a failure listener
                .addOnFailureListener(e -> {
                    // Handle the error
                    Log.e("TEST", "Get json from OpenAI failed: " + e.getMessage());
                    this.latestJsonString = null;
                });
    }

    public List<String> getLatestTranslationList() {
        return latestTranslation;
    }

    public String getLatestLanguage() {
        return latestLanguage;
    }

}