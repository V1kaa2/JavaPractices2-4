package pract3.part3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CountryMenu extends JFrame {

    public CountryMenu() {
        super("Hello Swing");

        setSize(320, 130);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Список стран
        String[] countries = {
                "Australia", "China", "England", "Russia"
        };

        // Информация о странах
        String[] descriptions = {
                "Australia - Canberra",
                "China - Beijing",
                "England - London",
                "Russia - Moscow"
        };

        JComboBox<String> menu = new JComboBox<>(countries);

        JLabel info = new JLabel("Australia - Canberra");

        add(menu);
        add(info);

        // Обработка выбора страны
        menu.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                info.setText(
                        descriptions[menu.getSelectedIndex()]);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new CountryMenu();
    }
}