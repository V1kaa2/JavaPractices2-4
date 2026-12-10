package pract3.part3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorTwo extends JFrame {

    JTextField num1 = new JTextField(10);
    JTextField num2 = new JTextField(10);

    public CalculatorTwo() {
        super("Calculator");

        setLayout(new FlowLayout());
        setSize(300, 180);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new JLabel("1st Number"));
        add(num1);

        add(new JLabel("2nd Number"));
        add(num2);

        // Создаем кнопки арифметических операций
        String[] operations = {"+", "-", "*", "/"};

        for (String operation : operations) {
            JButton button = new JButton(operation);
            add(button);

            // Обработка нажатия кнопки
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        double a = Double.parseDouble(num1.getText());
                        double b = Double.parseDouble(num2.getText());
                        double result = 0;

                        switch (operation) {
                            case "+":
                                result = a + b;
                                break;
                            case "-":
                                result = a - b;
                                break;
                            case "*":
                                result = a * b;
                                break;
                            case "/":
                                if (b == 0) {
                                    JOptionPane.showMessageDialog(
                                            null, "Division by zero");
                                    return;
                                }
                                result = a / b;
                                break;
                        }

                        JOptionPane.showMessageDialog(
                                null, "Result = " + result);

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(
                                null, "Error in Numbers!");
                    }
                }
            });
        }

        setVisible(true);
    }

    public static void main(String[] args) {
        new CalculatorTwo();
    }
}