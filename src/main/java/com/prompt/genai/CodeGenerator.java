package com.prompt.genai;

import static com.prompt.genai.AiModelCreater.getCompletion;

public class CodeGenerator {

    /**
     * function  takes a natural language description and generates the corresponding code using Gemini model
     * @param description
     * @return String
     */
    public static String generateFunction(String description) {
        String prompt =
                "You are a Java code generator. " +
                        "Given a description, output ONLY the Java method — no imports, no class wrapper, " +
                        "no explanation, no markdown fences.\n\n" +

                        // ── One-shot example ──
                        "Description: \"Create a function named 'reverseString' that takes a String and returns it reversed.\"\n" +
                        "Code:\n" +
                        "public static String reverseString(String input) {\n" +
                        "    return new StringBuilder(input).reverse().toString();\n" +
                        "}\n\n" +

                        // ── Second example for style consistency ──
                        "Description: \"Create a function named 'calculateSum' that takes a two Integer and returns Integer sumas result after adding both Integers.\"\n" +
                        "Code:\n" +
                        "public static boolean calculateSum(Integer input1 ,Integer input2) {\n" +
                        "    return input1+input2;\n" +
                        "}\n\n" +

                        // ── Target ──
                        "Description: \"" + description + "\"\n" +
                        "Code:";

        return getCompletion(prompt).trim();
    }

    /**
     *
     * main method to test above function
     */
    public static void main(String[] args) {

        System.out.println(generateFunction("Create a function named 'calculateAverage' that takes a list of numbers and returns their average."));
    }
}
