import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;

public class ChatBotApp {

    private static HashMap<String, String> responses = new HashMap<>();

    public static void main(String[] args) {
        // Set responses
        responses.put("hi", "Hello! I'm Veronica. How can I assist you today?");
        responses.put("hello", "Hi there! I'm Veronica. What can I do for you?");
        responses.put("how are you", "I'm Veronica, your assistant. I'm doing great!");
        responses.put("what is your name", "I'm Veronica, your virtual assistant.");
        responses.put("who are you", "I'm Veronica — your helpful Java chatbot!");
        responses.put("bye", "Goodbye! Veronica is always here when you need me.");
        responses.put("help", "Try typing: 'open youtube', 'what's the time', 'tell me a joke', or 'who are you'.");

        responses.put("what's the date", "Today's date is: " + LocalDate.now());
        responses.put("what is the date", "Today's date is: " + LocalDate.now());

        responses.put("what's the time", "Current time is: " + LocalTime.now().withNano(0));
        responses.put("what is the time", "Current time is: " + LocalTime.now().withNano(0));

        responses.put("tell me a joke", "Why did the programmer quit his job? Because he didn't get arrays!");
        responses.put("what's the weather", "I'm not connected to live weather data yet, but I hope it's nice out!");
        responses.put("thank you", "You're welcome! Veronica's always happy to help.");
        responses.put("thanks", "No problem at all — that's what I'm here for!");
        responses.put("i love you", "Aww! Veronica loves helping you too!");
        responses.put("you are smart", "Thank you! Veronica was programmed to impress 😉");
        responses.put("who made you", "I was created by a Java developer like you!");

        // GUI Setup
        JFrame frame = new JFrame("Chat with Veronica");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Chat area
        JTextArea chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field and button
        JTextField inputField = new JTextField();
        inputField.setPreferredSize(new Dimension(300, 30));
        JButton sendButton = new JButton("Send");

        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        inputPanel.add(inputField);
        inputPanel.add(sendButton);

        // Add components to frame
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
        frame.getContentPane().add(inputPanel, BorderLayout.SOUTH);

        // Message handling
        ActionListener sendAction = e -> {
            String userText = inputField.getText().toLowerCase().trim();
            if (!userText.isEmpty()) {
                chatArea.append("You: " + userText + "\n");
                String response = getResponse(userText);
                chatArea.append("Veronica: " + response + "\n\n");
                inputField.setText("");

                if (userText.contains("open youtube")) {
                    openWebpage("https://www.youtube.com");
                } else if (userText.contains("open spotify")) {
                    openWebpage("https://www.spotify.com");
                }
            }
        };

        sendButton.addActionListener(sendAction);
        inputField.addActionListener(sendAction);

        frame.setVisible(true);
    }

    // Match response to user input
    private static String getResponse(String input) {
        for (String key : responses.keySet()) {
            if (input.contains(key)) {
                return responses.get(key);
            }
        }

        if (input.contains("open youtube")) {
            return "Opening YouTube...";
        } else if (input.contains("open spotify")) {
            return "Opening Spotify...";
        }

        return "Sorry, I don't understand. Try typing 'help'.";
    }

    // Open a link in the default browser
    private static void openWebpage(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
