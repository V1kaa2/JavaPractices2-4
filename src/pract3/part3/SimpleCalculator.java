package pract3.part3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame {

    JTextField display = new JTextField();

    double first;
    String operator = "";
    boolean fresh = true;

    public SimpleCalculator() {
        super("Simple Calculator");

        setSize(320, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Поле отображения чисел
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);

        add(display, BorderLayout.NORTH);

        // Создаем панель с кнопками
        JPanel panel = new JPanel(new GridLayout(4, 4, 8, 8));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String key : buttons) {
            JButton button = new JButton(key);

            panel.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    press(key);
                }
            });
        }

        add(panel, BorderLayout.CENTER);

        add(new JLabel("Simple Calculator",
                SwingConstants.CENTER), BorderLayout.SOUTH);

        setVisible(true);
    }

    // Обработка нажатия кнопок
    void press(String key) {

        if ("0123456789.".contains(key)) {

            if (fresh) {
                display.setText("");
                fresh = false;
            }

            if (key.equals(".")
                    && display.getText().contains(".")) {
                return;
            }

            if (key.equals(".")
                    && display.getText().isEmpty()) {
                display.setText("0");
            }

            display.setText(display.getText() + key);
            return;
        }

        if (display.getText().isEmpty()
                || display.getText().equals("Error")) {
            return;
        }

        double value = Double.parseDouble(display.getText());

        // Выполнение арифметических операций
        if (!operator.isEmpty() && !fresh) {

            switch (operator) {
                case "+":
                    value = first + value;
                    break;

                case "-":
                    value = first - value;
                    break;

                case "*":
                    value = first * value;
                    break;

                case "/":
                    if (value == 0) {
                        display.setText("Error");
                        operator = "";
                        fresh = true;
                        return;
                    }

                    value = first / value;
                    break;
            }

            display.setText(Double.toString(value));
        }

        first = value;

        operator = key.equals("=") ? "" : key;

        fresh = true;
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}