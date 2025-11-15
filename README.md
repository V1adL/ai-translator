# AI Translator & Grammar Tutor

A Java Spring Boot application that not only translates text from Ukrainian to English but also acts as an AI Tutor, providing detailed grammatical explanations for the used tenses, articles, and advanced structures (Conditionals, Passive Voice, Modals).

Powered by **Google Gemini-2.5-flash API**.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.7-green)

## ✨ Features

* **Smart Translation:** Natural translation using Google's LLM.
* **Grammar Analysis:** Automatically detects and explains:
    * **Tenses:** Why Present Perfect vs Past Simple?
    * **Articles:** Explanation for every 'a', 'an', 'the'.
    * **Advanced Grammar:** Detects Passive Voice, Conditionals, and Modals if they appear in the text.
* **Clean UI:** Simple and responsive web interface using Thymeleaf.
* **Fast & Free:** Uses the efficient Gemini-2.5-flash model.

## 🛠️ Tech Stack

* **Backend:** Java 17, Spring Boot (Web, Thymeleaf)
* **AI Integration:** Google Gen AI SDK (`google-genai`)
* **Frontend:** HTML5, CSS3, Thymeleaf
* **Build Tool:** Maven

## 🚀 Getting Started

### Prerequisites
* Java 17 or higher
* Maven
* Google AI Studio API Key (Get it [here](https://aistudio.google.com/))

### Installation

1.  **Clone the repository**
    ```bash
    git clone [https://github.com/V1adL/ai-translator.git](https://github.com/V1adL/ai-translator.git)
    cd ai-translator
    ```

2.  **Configure API Key**
    Open `src/main/resources/application.properties` and add your key:
    ```properties
    gemini.api.key=YOUR_GOOGLE_API_KEY_HERE
    ```

3.  **Run the application**
    ```bash
    mvn spring-boot:run
    ```

4.  **Access the App**
    Open your browser and go to: `http://localhost:8080`
