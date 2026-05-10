package com.prompt.genai;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;

import static com.prompt.genai.AiModelCreater.getCompletion;


public class ClassifierService {

    /**
     * Function takes a user support ticket and does two things:
     * 1.  **Classifies** it into one of five categories: `Bug`, `Feature Request`, `Question`, `Praise`, or `Complaint`.
     * 2.  **Assigns** a priority level: `Low`, `Medium`, or `High`.
     *
     * @return an Map Object of response
     */
    public static Map<String, Object> supportTicketAssigner( String ticketText) {
        String prompt =
                "You are a support ticket triage assistant.\n" +
                        "Classify the ticket into EXACTLY one category: Bug, Feature Request, Question, Praise, or Complaint.\n" +
                        "Assign a priority level: Low, Medium, or High.\n" +
                        "Example Rules:\n" +
                        "  - Bug blocking login/payment/data loss → High\n" +
                        "  - Bug with a workaround → Medium\n" +
                        "  - Feature Request or Question → Low\n" +
                        "  - Praise → Low\n" +
                        "  - Complaint about billing or service outage → High\n" +
                        "  - General complaint → Medium\n" +
                        "Respond ONLY with a valid JSON object like {\"category\": \"Bug\", \"priority\": \"High\"}.\n\n" +

                        "---\n" +
                        "Ticket: \"I can't log in at all – Saying 'invalid credentials' even after resetting my password.\"\n" +
                        "Output: {\"category\": \"Bug\", \"priority\": \"High\"}\n\n" +

                        "---\n" +
                        "Ticket: \"The login button sometimes says can not login, but refreshing usually fixes it.\"\n" +
                        "Output: {\"category\": \"Bug\", \"priority\": \"Medium\"}\n\n" +

                        "---\n" +
                        "Ticket: \"It would be best if you could add pay by Upi shortcuts homepage.\"\n" +
                        "Output: {\"category\": \"Feature Request\", \"priority\": \"Low\"}\n\n" +

                        "---\n" +
                        "Ticket: \"Your support team was incredibly helpful and resolved my issue in minutes. Thank you!\"\n" +
                        "Output: {\"category\": \"Praise\", \"priority\": \"Low\"}\n\n" +

                        "---\n" +
                        "Ticket: \"I was charged twice this month and nobody has responded to my emails for a week.\"\n" +
                        "Output: {\"category\": \"Complaint\", \"priority\": \"High\"}\n\n" +

                        "---\n" +
                        "Ticket: \"" + ticketText + "\"\n" +
                        "Output:";

        String response = getCompletion( prompt).trim();

        int jsonStart = response.indexOf('{');
        int jsonEnd   = response.lastIndexOf('}') + 1;
        if (jsonStart == -1 || jsonEnd == 0) return null;

        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(response.substring(jsonStart, jsonEnd), Map.class);
        } catch (Exception e) {
            System.out.println("Task 1 – JSON parse error: " + e.getMessage());
            return null;
        }
    }

    /**
     *
     * main method to test above function
     */
    public static void main(String[] args) {

        System.out.println(supportTicketAssigner("I can't seem to reset my password. The link you sent me has expired."));
    }
}
