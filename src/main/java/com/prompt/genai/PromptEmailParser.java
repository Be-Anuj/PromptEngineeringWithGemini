package com.prompt.genai;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

import static com.prompt.genai.AiModelCreater.getCompletion;


public class PromptEmailParser {

    /**
     * the function instruct the model to identify the *most likely* signature to be the sender's and ignore others (e.g., in a forwarded email chain).
     *
     *  function  return a JSON object or `None` if no clear signature is found
     * @param text
     * @return Json Map
     */
    public static Map<String, Object> parseEmailBody(String text) {
        String prompt = "Extract the Name, Email, and Phone from the text below and provide it as a valid JSON object. " +
                "If a field is missing, use null.\n\n" +
                "---\nText: \"Please reach out to Jane Doe at jane.d@example.com.\"\nOutput:\n" +
                "---\nText: \"You can contact me, John Smith, on my mobile at (123) 456-7890. My email is j.smith@workplace.net.\"\nOutput:\n" +
                "{\n  \"name\": \"John Smith\",\n  \"email\": \"j.smith@workplace.net\",\n  \"phone\": \"(123) 456-7890\"\n}\n" +
                "Emails may contain multiple signatures (e.g. from forwarded threads).\n" +
                " Identify the PRIMARY sender — the person who wrote the OUTERMOST (most recent) part of the email.\n" +
                " Extract their Name, Email, and Phone from their signature.\n" +
                " Ignore any contact details that belong to forwarded or quoted messages.\n" +
                "--- example \n" +
                "Email:\n" +
                "FYI – forwarding this for context.\n\n" +
                "Regards,\n" +
                "raja Kumar\n" +
                "raja.Kumar@studio.com\n\n" +
                "---------- Forwarded message ----------\n" +
                "From: Gary Sinise <gary.s@old.com>\n" +
                "Could you please review the attached contract?\n\n" +
                "Gary Sinise | gary.s@old.com | (312) 555-0187\n" +
                "Output: {\"name\": \"raja Kumar\", \"email\": \"raja.Kumar@studio.com\", \"phone\": null}\n\n" +
                "return a json object containing name,email and phone \n" +
                "---\nText: \"" + text + "\"\nOutput:";
        String response = getCompletion(prompt);

        int jsonStart = response.indexOf('{');
        int jsonEnd = response.lastIndexOf('}') + 1;
        if (jsonStart == -1 || jsonEnd == 0) return null;
        String jsonString = response.substring(jsonStart, jsonEnd);

        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonString, Map.class);
        } catch (Exception e) {
            System.out.println("Error parsing JSON: " + e.getMessage());
            return null;
        }
    }

    /**
     *
     * main method to test above function
     */
    public static void main(String[] args) {

        System.out.println(parseEmailBody(" \"Hi,\\n\\nPlease find the invoice attached. Let me know if you have questions.\\n\\n\" +\n" +
                "                        \"Best regards,\\nAlice Johnson\\nalice.j@mycompany.com\\n+44 20 7946 0100\\n\\n\" +\n" +
                "                        \"------- Forwarded message -------\\n\" +\n" +
                "                        \"From: Bob Lee <bob.lee@vendor.net>\\nDate: Mon, 1 Jan 2024\\n\\n\" +\n" +
                "                        \"Here is the original quote as requested.\\n\\nBob Lee | bob.lee@vendor.net | (555) 123-4567\";"));
    }
}
