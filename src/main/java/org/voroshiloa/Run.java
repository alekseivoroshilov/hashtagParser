package org.voroshiloa;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class Run {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Number Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        JPanel scroll = new JPanel();
        panel.setLayout(new BorderLayout());

        JTextArea txtField = new JTextArea(10, 30);
        JScrollPane scrollPane = new JScrollPane(txtField);
        scrollPane.setMaximumSize(new Dimension(800, 500));
        JTextField numberField = new JTextField(10);
        numberField.setPreferredSize(new Dimension(numberField.getPreferredSize().width, 50));
        JButton calculateButton = new JButton("Copy random words");
        calculateButton.setPreferredSize(new Dimension(calculateButton.getPreferredSize().width, 50));

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String editTextFieldText = txtField.getText();
                String inputTextNumber = numberField.getText();
                try {
                    int number = Integer.parseInt(inputTextNumber);
                    List<String> result = editTextFieldText.isEmpty() ? calculateResult(number) : calculateEditTextResult(editTextFieldText, number);
                    String resultText = Arrays.toString(result.toArray())
                            .replace("[", "")
                            .replace("]", "")
                            .replace(",", "");

                    // Copy result to clipboard
                    Toolkit.getDefaultToolkit().getSystemClipboard().setContents(
                            new StringSelection(resultText), null);

                    JOptionPane.showMessageDialog(frame,
                            "Ready to paste: " + resultText + " (copied to clipboard)",
                            "Calculation Result",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid input. Please enter a valid number.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            ex.getMessage() + " //at// " + Arrays.toString(ex.getStackTrace()),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);


        //panel.add(txtField);

        frame.add(scroll);
        panel.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel);
        panel.add(calculateButton, BorderLayout.SOUTH);
        panel.add(numberField, BorderLayout.NORTH);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    private static List<String> calculateResult (int number) {
        //String inputPath = System.getProperty("user.dir") + File.separator + "input.txt";
        //String outputFile = System.getProperty("user.dir") + File.separator + "output.txt";
        String documentsPath = System.getProperty("user.home") + File.separator + "Documents" + File.separator + "Hastags" + File.separator;
        String inputPath = documentsPath + "input.txt";
        String outputFile = documentsPath + "output.txt";

        List<String> words = FileHelper.readWordsFromFile(inputPath);
        List<String> randomWords = FileHelper.selectRandomWords(words, number);
        FileHelper.writeWordsToFile(randomWords, outputFile);
        return randomWords;
    }

    private static List<String> calculateEditTextResult (String input, int number) {
        List<String> words = FileHelper.selectHashTagsOnlyFromStringAsList(input);
        return FileHelper.selectRandomWords(words, number);
    }
}