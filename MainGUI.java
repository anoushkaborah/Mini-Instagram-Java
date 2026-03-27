import javax.swing.*;
import java.awt.*;
import java.util.*;

public class MainGUI {
    private JFrame frame;
    private JTextField inputField;
    private JTextArea feedArea;
    private java.util.List<Post> posts;

    public MainGUI() {
        posts = new ArrayList<>();

        frame = new JFrame("Mini Instagram");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        inputField = new JTextField();
        JButton postButton = new JButton("Post");
        JButton viewButton = new JButton("View Feed");

        feedArea = new JTextArea();
        feedArea.setEditable(false);

        postButton.addActionListener(e -> addPost());
        viewButton.addActionListener(e -> showFeed());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,1));
        panel.add(inputField);
        panel.add(postButton);
        panel.add(viewButton);

        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(feedArea), BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private void addPost() {
        String text = inputField.getText();
        if (!text.isEmpty()) {
            posts.add(new Post(text));
            inputField.setText("");
        }
    }

    private void showFeed() {
        feedArea.setText("");
        for (Post p : posts) {
            feedArea.append(p + "\n");
        }
    }

    public static void main(String[] args) {
        new MainGUI();
    }
}