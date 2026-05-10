# Advanced API Integration and Prompt Engineering with Gemini

This repository is designed for developers to master interaction with Large Language Models (LLMs) via api. We will cover the essentials of making API calls and then dive deep into practical prompt engineering techniques.

The goal is to move beyond simple queries and learn how to build reliable, predictable, and sophisticated applications powered by LLMs.

### 🎯 What You'll Learn:

* **API Integration:**
    * Setting up the gemini client in Java.
    * Making API calls and parsing responses.
* **Prompt Engineering Techniques:**
    * Zero-shot, One-shot, and Few-shot Inferencing.
    * Chain of Thought (CoT) Reasoning for complex problems.
    * Using Prompt Templates for building scalable applications.
* **Practical Application:**
    * Building a simple, robust JSON extractor.

## Features

- **Prompt Engineering**: Zero-shot, one-shot, few-shot, and chain-of-thought reasoning.
- **Practical Examples**:
  - Sentiment analysis
  - Support ticket classification and prioritization
  - Logic problem solving
  - Code generation from natural language
  -  JSON extraction from emails

# 1. Project Structure

A typical Maven project for this use case might look like:
All these classes demonstrate prompt engineering practises

- **AiModelCreater.java**: Basic API setup and test call.
- **ClassifierService.java**: Support ticket classifier and prioritizer.
- **PuzzleProblemSolver.java**: Chain-of-thought logic solver.
- **CodeGenerator.java**:  Code generator from description.
- **PromptEmailParser.java**: Robust email parsing for contact info.

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.8 or higher
-  API Key (gemini api key)

### Setup

1. **Clone the repository:**

2. **Set your DIAL API key:**
    ``` Replace your gemini api key at  com.prompt.genai.AiModelCreater#apiKey ```

3. **Build the project:**
    ```bash
    mvn clean install
    ```

4. **Run an example:**
   ``` 
   Run main methods to see prompts working 
   ```

