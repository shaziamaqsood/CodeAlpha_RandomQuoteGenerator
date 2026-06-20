import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

public class RandomQuoteApp extends JFrame {

    JLabel quoteLabel = new JLabel("", SwingConstants.CENTER);
    JLabel authorLabel = new JLabel("", SwingConstants.CENTER);

    JButton newQuoteBtn = new JButton("✨ New Quote");
    JButton addFavoriteBtn = new JButton("❤ Add to Favorites");
    JButton favoriteBtn = new JButton("Favorites");

    ArrayList<String[]> quotes = new ArrayList<>();
    ArrayList<Integer> favorites = new ArrayList<>();

    Random random = new Random();

    int currentIndex = 0;

    public RandomQuoteApp() {

        setTitle("Random Quote Generator");

        setSize(800, 450);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel();

        mainPanel.setBackground(new Color(30, 30, 60));

        mainPanel.setLayout(new BorderLayout(20, 20));

        // Quote Label

        quoteLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        quoteLabel.setForeground(Color.WHITE);

        quoteLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        50,
                        40,
                        10,
                        40
                )
        );

        // Author Label

        authorLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.ITALIC,
                        22
                )
        );

        authorLabel.setForeground(
                new Color(
                        220,
                        220,
                        220
                )
        );

        // Center Panel

        JPanel center = new JPanel(
                new GridLayout(
                        2,
                        1,
                        10,
                        10
                )
        );

        center.setOpaque(false);

        center.add(quoteLabel);

        center.add(authorLabel);

        // New Quote Button

        newQuoteBtn.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        newQuoteBtn.setBackground(
                new Color(
                        0,
                        153,
                        255
                )
        );

        newQuoteBtn.setForeground(Color.WHITE);

        newQuoteBtn.setFocusPainted(false);

        // Add Favorite Button

        addFavoriteBtn.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        addFavoriteBtn.setBackground(
                new Color(
                        255,
                        105,
                        180
                )
        );

        addFavoriteBtn.setForeground(Color.WHITE);

        addFavoriteBtn.setFocusPainted(false);

        // Favorites Button

        favoriteBtn.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        favoriteBtn.setBackground(
                new Color(
                        255,
                        165,
                        0
                )
        );

        favoriteBtn.setForeground(Color.WHITE);

        favoriteBtn.setFocusPainted(false);

        // Bottom Panel

        JPanel bottom = new JPanel();

        bottom.setOpaque(false);

        bottom.add(newQuoteBtn);

        bottom.add(addFavoriteBtn);

        bottom.add(favoriteBtn);

        // Add to Main Panel

        mainPanel.add(
                center,
                BorderLayout.CENTER
        );

        mainPanel.add(
                bottom,
                BorderLayout.SOUTH
        );

        add(mainPanel);

        // Load Quotes

        loadQuotes();

        // Button Actions

        newQuoteBtn.addActionListener(

                e -> showRandomQuote()

        );

        addFavoriteBtn.addActionListener(e -> {

            if (

                    !favorites.contains(

                            currentIndex

                    )

            ) {

                favorites.add(

                        currentIndex

                );

                JOptionPane.showMessageDialog(

                        this,

                        "Quote added to Favorites!"

                );

            }

            else {

                JOptionPane.showMessageDialog(

                        this,

                        "This quote is already in Favorites."

                );

            }

        });

        favoriteBtn.addActionListener(e -> {

            if (

                    favorites.size()

                            ==

                            0

            ) {

                JOptionPane.showMessageDialog(

                        this,

                        "No favorite quotes."

                );

                return;

            }

            StringBuilder s =

                    new StringBuilder();

            for (

                    int i :

                    favorites

            ) {

                s.append("• ")

                        .append(

                                quotes.get(i)[0]

                        )

                        .append("\n")

                        .append("- ")

                        .append(

                                quotes.get(i)[1]

                        )

                        .append("\n\n");

            }

            JTextArea area =

                    new JTextArea(

                            s.toString()

                    );

            area.setEditable(false);

            area.setLineWrap(true);

            area.setWrapStyleWord(true);

            area.setFont(

                    new Font(

                            "Segoe UI",

                            Font.PLAIN,

                            16

                    )

            );

            JScrollPane scroll =

                    new JScrollPane(

                            area

                    );

            scroll.setPreferredSize(

                    new Dimension(

                            550,

                            300

                    )

            );

            JOptionPane.showMessageDialog(

                    this,

                    scroll,

                    "Favorite Quotes",

                    JOptionPane.PLAIN_MESSAGE

            );

        });

        // First Quote

        showRandomQuote();

        setVisible(true);

    }

    void loadQuotes() {

        try (

                BufferedReader br =

                        new BufferedReader(

                                new FileReader(

                                        "quotes.txt"

                                )

                        )

        ) {

            String line;

            while (

                    (line = br.readLine())

                            != null

            ) {

                if (

                        line.contains("|")

                ) {

                    quotes.add(

                            line.split("\\|")

                    );

                }

            }

        }

        catch (

                IOException e

        ) {

            JOptionPane.showMessageDialog(

                    this,

                    "Error loading quotes.txt"

            );

        }

    }

    void showRandomQuote() {

        currentIndex =

                random.nextInt(

                        quotes.size()

                );

        quoteLabel.setText(

                "<html><center>\""

                        +

                        quotes.get(currentIndex)[0]

                        +

                        "\"</center></html>"

        );

        authorLabel.setText(

                "- "

                        +

                        quotes.get(currentIndex)[1]

        );

    }

    public static void main(String[] args) {

        new RandomQuoteApp();

    }

}