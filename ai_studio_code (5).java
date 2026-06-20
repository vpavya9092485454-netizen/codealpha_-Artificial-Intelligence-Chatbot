import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class AIChatbot extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private Map<String, String> knowledgeBase;

    public AIChatbot() {
        // Initialize Knowledge Base (Rule-based NLP)
        knowledgeBase = new HashMap<>();
        initializeKnowledgeBase();

        // UI Setup
        setTitle("CodeAlpha AI Chatbot");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setBackground(new Color(245, 245, 245));
        JScrollPane scrollPane = new JScrollPane(chatArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        sendButton = new JButton("Send");
        sendButton.setBackground(new Color(0, 123, 255));
        sendButton.setForeground(Color.WHITE);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);
        add(inputPanel, BorderLayout.SOUTH);

        // Action Listeners
        sendButton.addActionListener(e -> handleUserInput());
        inputField.addActionListener(e -> handleUserInput());

        // Initial Greeting
        chatArea.append("Bot: Hello! I am your AI assistant. How can I help you today?\n");
    }

    private void initializeKnowledgeBase() {
        knowledgeBase.put("hi", "Hello! How can I assist you with your Java internship?");
        knowledgeBase.put("hello", "Greetings! Hope you are having a productive day.");
        knowledgeBase.put("how are you", "I'm a bot, so I don't have feelings, but I'm functioning perfectly! How about you?");
        knowledgeBase.put("who are you", "I am an AI Chatbot developed for the CodeAlpha Java Programming internship.");
        knowledgeBase.put("tasks", "You have 4 tasks available: Grade Tracker, Stock Platform, AI Chatbot, and Hotel System.");
        knowledgeBase.put("help", "You can ask me about internship tasks, programming tips, or just say 'hello'.");
        knowledgeBase.put("java", "Java is a powerful object-oriented programming language used worldwide.");
        knowledgeBase.put("codealpha", "CodeAlpha is a platform that provides internship opportunities to enhance technical skills.");
        knowledgeBase.put("bye", "Goodbye! Happy coding!");
    }

    private void handleUserInput() {
        String userText = inputField.getText().trim().toLowerCase();
        if (userText.isEmpty()) return;

        chatArea.append("You: " + inputField.getText() + "\n");
        inputField.setText("");

        String response = getResponse(userText);
        chatArea.append("Bot: " + response + "\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength()); // Scroll to bottom
    }

    private String getResponse(String input) {
        // Basic NLP: Search for keywords within the input string
        for (String key : knowledgeBase.keySet()) {
            if (input.contains(key)) {
                return knowledgeBase.get(key);
            }
        }
        return "I'm sorry, I don't understand that yet. Can you try rephrasing? You can ask me about 'tasks' or 'help'.";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AIChatbot bot = new AIChatbot();
            bot.setLocationRelativeTo(null); // Center on screen
            bot.setVisible(true);
        });
    }
}