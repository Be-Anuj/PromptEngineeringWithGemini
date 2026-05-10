package com.prompt.genai;

import static com.prompt.genai.AiModelCreater.getCompletion;

public class PuzzleProblemSolver {

    /**
     *
     * this function uses **Chain of Thought (CoT)** reasoning that guides the LLM to solve a puzzle step-by-step.
     *
     * take the puzzle text and return the final order.
     * @param puzzle
     * @return String ordered steps that solves the puzzle
     */
    public static String solveLogicPuzzle(String puzzle) {
        String prompt =
                "Solve the following logic puzzle step-by-step. " +
                        "List every deduction clearly, then state the final answer.\n\n" +

                        "Q: Three siblings – Anna, Beth, and Carl – each have a different pet: a cat, a dog, and a fish. " +
                        "Anna does not have the cat. Carl has the dog. Who has what pet?\n" +
                        "A: Let me work through this step by step.\n" +
                        "  Step 1 – Carl has the dog (given directly).\n" +
                        "  Step 2 – Anna does not have the cat, and the dog is taken by Carl, " +
                        "so Anna must have the fish.\n" +
                        "  Step 3 – Beth is the only sibling left, so Beth has the cat.\n" +
                        "  Final answer: Anna → fish, Beth → cat, Carl → dog.\n\n" +


                        "---\n" +

                        "Q: " + puzzle + "\n" +
                        "A:";

        return getCompletion( prompt).trim();
    }

    /**
     *
     * main method to test above function
     */
    public static void main(String[] args) {

        System.out.println(solveLogicPuzzle("Four friends, Alex, Ben, Chris, and David, are standing in a line. Chris is not at either end. Ben is directly in front of Alex. David is somewhere behind Chris. Determine the order of the friends from front to back."));
    }
}
