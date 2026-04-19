import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AIChatBot {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userInput;

        System.out.println("AI Chatbot: Hello! I am your AI Chatbot. Type 'bye' to exit.");

        while (true) {
            System.out.print("You: ");
            userInput = sc.nextLine().toLowerCase();

            if (userInput.contains("hello") || userInput.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            }
            else if (userInput.contains("how are you")) {
                System.out.println("Bot: I am just a program, but I am doing great!");
            }
            else if (userInput.contains("time")) {
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
                LocalDateTime now = LocalDateTime.now();
                System.out.println("Bot: Current time is " + dtf.format(now));
            }
            else if (userInput.contains("date")) {
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDateTime now = LocalDateTime.now();
                System.out.println("Bot: Today's date is " + dtf.format(now));
            }
            else if (userInput.contains("your name")) {
                System.out.println("Bot: My name is Java AI Chatbot.");
            }
            else if (userInput.contains("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }
            else {
                System.out.println("Bot: Sorry, I don't understand that.");
            }
        }

        sc.close();
    }
}
