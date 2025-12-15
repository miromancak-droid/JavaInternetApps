package org.yourcompany.Zadanie;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class AdvancedDiceRoller extends JFrame {
    //Komponenty
    private JComboBox<String> diceSelector;
    private JSpinner diceCountSpinner;
    private JLabel resultLabel;
    private JButton rollButton;
    private JTextArea historyArea;
    //Generator náhodnych čisel
    private Random random = new Random();

    public AdvancedDiceRoller() {
        setTitle("Hod Kockou");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Horný panel: výber kocky + počet kociek ---
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());

        String[] diceTypes = {"D4", "D6", "D8", "D10", "D12", "D20"};
        diceSelector = new JComboBox<>(diceTypes);
        // Spinner: predvolená hodnota 1, min 1, max 10, krok 1
        diceCountSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        // Pridanie komponentov do horného panelu
        topPanel.add(new JLabel("Typ kocky:"));
        topPanel.add(diceSelector);

        topPanel.add(new JLabel("Počet kocky:"));
        topPanel.add(diceCountSpinner);

        // --- Stred: veľký výsledok ---
        resultLabel = new JLabel("Hoď kockou!", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 32));

        // --- Tlačidlo ---
        rollButton = new JButton("Hod");
        rollButton.setFont(new Font("Arial", Font.BOLD, 18));
        rollButton.addActionListener(this::rollDice);

        // --- História ---
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(historyArea);

        add(topPanel, BorderLayout.NORTH);
        add(resultLabel, BorderLayout.CENTER);
        add(rollButton, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.EAST);
    }
    //Metoda Hodu
    private void rollDice(ActionEvent e) {
        rollButton.setEnabled(false);
        //Zistime kocky a vezmeme z nej čislo
        String selected = (String) diceSelector.getSelectedItem();
        int max = Integer.parseInt(selected.substring(1));
        //Zistime počet kociek
        int diceCount = (int) diceCountSpinner.getValue();

        // ANIMÁCIA
        Timer timer = new Timer(50, null);
        final int[] counter = {0};
        final int animationSteps = 15;

        timer.addActionListener(event -> {
            counter[0]++;

            // Zobrazi náhodné hodnoty počas animácie
            StringBuilder rollingDisplay = new StringBuilder("Hádžem: ");
            for (int i = 0; i < diceCount; i++) {
                rollingDisplay.append(random.nextInt(max) + 1).append(" ");
            }
            resultLabel.setText(rollingDisplay.toString());

            if (counter[0] >= animationSteps) {
                timer.stop();

                // FINÁLNE HODNOTY
                int[] results = new int[diceCount];
                int sum = 0;

                for (int i = 0; i < diceCount; i++) {
                    results[i] = random.nextInt(max) + 1;
                    sum += results[i];
                }
                //Výpis výsledku
                StringBuilder finalDisplay = new StringBuilder("Výsledok: ");
                for (int value : results) {
                    finalDisplay.append(value).append(" ");
                }
                finalDisplay.append(" | Súčet = ").append(sum);

                resultLabel.setText(finalDisplay.toString());

                // Zápis do histórie
                historyArea.append(selected + " x" + diceCount + " -> ");
                for (int v : results) historyArea.append(v + " ");
                historyArea.append("| Súčet = " + sum + "\n");

                rollButton.setEnabled(true);
            }
        });

        timer.start();
    }
    // Správne spustenie Swing aplikácie
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AdvancedDiceRoller app = new AdvancedDiceRoller();
            app.setVisible(true);
        });
    }
}
