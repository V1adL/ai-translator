package com.project.ai_translator.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TranslationService {
    @Value("${gemini.api.key}")
    private String apiKey;

    public String translate(String textToTranslate) {
        Client client = Client.builder().apiKey(apiKey).build();

        String prompt = """
                Role: You are an expert English teacher explaining grammar to a Ukrainian student.
                
                Task:
                1. Translate the input text from Ukrainian to English (keep it natural).
                2. Perform a DETAILED grammar analysis of the **ENGLISH TRANSLATION**.
                
                STRICT ANALYSIS RULES:
                - Analyze the **ENGLISH** translation, NOT the Ukrainian source text.
                - Explanation language: **UKRAINIAN**.
                
                1.  Check the language of the 'Input text' below.
                
                                2.  **IF the language is UKRAINIAN:**
                                    a. Translate it to English.
                                    b. Provide a DETAILED grammar analysis (Tenses, Articles, Passives) in UKRAINIAN.
                                    c. Use the "Success Format" for your response.
                
                                3.  **IF the language is NOT UKRAINIAN (e.g., English, Spanish, Russian, etc.):**
                                    a. DO NOT translate it.
                                    b. Respond ONLY with the exact error phrase: "Будь ласка, введіть текст українською мовою."
                                    c. Use the "Error Format" for your response.
              
                REQUIRED SECTIONS IN ANALYSIS:
                
                1. **Часи (Tenses):**
                   - Name the tense (e.g., Present Perfect, Past Continuous).
                   - Explain WHY it is used here (context, duration, result).
                
                2. **Артиклі (Articles):**
                   - Explain every 'a', 'an', 'the' or absence of article (Zero article).
                   - Focus on specific vs non-specific, first mention vs known object.
                
                3. **Складні конструкції (Advanced Grammar) - INCLUDE ONLY IF PRESENT:**
                   - **Conditionals (Умовні речення):** Identify the type (0, 1st, 2nd, 3rd, Mixed). Explain the structure (If + Tense).
                   - **Passive Voice (Пасивний стан):** Highlight where the object receives the action (e.g., "was done"). Explain why passive is better here.
                   - **Modal Verbs (Модальні дієслова):** Explain the nuance of 'can', 'should', 'must', 'might', 'would' etc.
                   - **Infinitive vs Gerund:** Explain why 'to do' or 'doing' was chosen after a verb.
                
                OUTPUT FORMAT:
                Translation:
                {English text here}
                
                Grammar Analysis:
                **Часи (Tenses):**
                - {Quote}: {Explanation}
                ...
                
                **Артиклі (Articles):**
                - {Quote}: {Explanation}
                ...
                
                **Граматичні нюанси (Advanced):**
                - {Quote}: {Explanation of Conditional/Passive/Modal if present}
                (If none of these exist, do not write this section)
                
                Input text: %s
                """.formatted(textToTranslate);

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null);
        return response.text();
    }

}
