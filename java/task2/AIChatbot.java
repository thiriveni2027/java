import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// ---------- Simple rule-based NLP Chatbot ----------
public class AIChatbot {

    // Knowledge base: keyword -> response
    static Map<String, String> knowledgeBase = new HashMap<>();

    static void loadKnowledgeBase() {
        knowledgeBase.put("hello", "Hi there! How can I help you today?");
        knowledgeBase.put("hi", "Hello! What would you like to know?");
        knowledgeBase.put("name", "I am CodeAlpha ChatBot, your Java assistant.");
        knowledgeBase.put("time", "I don't have a real-time clock, but you can check your system time.");
        knowledgeBase.put("internship", "CodeAlpha internship requires completing 2 or 3 tasks from your domain.");
        knowledgeBase.put("help", "You can ask me about the internship, my name, or just chat!");
        knowledgeBase.put("bye", "Goodbye! Have a great day.");
        knowledgeBase.put("thanks", "You're welcome!");
        knowledgeBase.put("thank you", "You're welcome! Happy to help.");
    }

    // Very basic NLP: normalize input, check keyword match
    static String getResponse(String userInput) {
        String input = userInput.toLowerCase().trim();

        // Remove punctuation for simple normalization
        input = input.replaceAll("[^a-zA-Z0-9\\s]", "");

        for (String keyword : knowledgeBase.keySet()) {
            if (input.contains(keyword)) {
                return knowledgeBase.get(keyword);
            }
        }

        // Fallback rule-based responses
        if (input.contains("how are you")) {
            return "I'm just a program, but I'm running perfectly!";
        }
        if (input.isEmpty()) {
            return "Please type something so I can help you.";
        }

        return "Sorry, I didn't understand that. Try asking about 'internship', 'help', or say 'hello'.";
    }

    public static void main(String[] args) {
        loadKnowledgeBase();
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CodeAlpha AI Chatbot =====");
        System.out.println("Type 'bye' to exit the chat.\n");

        while (true) {
            System.out.print("You: ");
            String userInput = sc.nextLine();

            String response = getResponse(userInput);
            System.out.println("Bot: " + response);

            if (userInput.toLowerCase().trim().equals("bye")) {
                break;
            }
        }

        sc.close();
    }
}