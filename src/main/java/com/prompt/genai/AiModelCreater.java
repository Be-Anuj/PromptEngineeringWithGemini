package com.prompt.genai;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;

public class AiModelCreater {
    private static String apiKey = "your-gemini-api-key";
    private static String modelName = "gemini-2.5-flash-lite";

    /**
     * Creates bean for interacting with  GoogleAiGeminiChat Ai Models
     *
     * @return an instance of ChatModel
     */
    public static ChatModel buildModel() {
             return GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .temperature(0.8)
                .maxOutputTokens(100)
                .modelName(modelName)
                .build();
    }

    /**
     * helper function for API Calls
     * @param prompt
     * @return
     */
    public static String getCompletion( String prompt) {

        return buildModel().chat(prompt);
    }
    /**
     * Created to test above buildModel() method working.
     *
     * print information about cricket generated with help of Google Gemini model
     */
    public static void main(String[] args) {
        String response = buildModel().chat("What is cricket");
        System.out.println(response);
    }
}