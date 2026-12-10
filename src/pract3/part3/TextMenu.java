package pract3.part3;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class TextMenu extends JFrame {

    JTextArea area = new JTextArea(
            "This is the area you can write text.", 5, 25);

    public TextMenu() {
        super("Hello Swing");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Создаем меню
        JMenuBar menuBar = new JMenuBar();

        JMenu file = new JMenu("File");
        JMenu edit = new JMenu("Edit");
        JMenu help = new JMenu("Help");

        // Создаем пункты меню
        JMenuItem save = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");

        JMenuItem copy = new JMenuItem("Copy");
        JMenuItem cut = new JMenuItem("Cut");
        JMenuItem paste = new JMenuItem("Paste");

        JMenuItem about = new JMenuItem("About");

        file.add(save);
        file.add(exit);

        edit.add(copy);
        edit.add(cut);
        edit.add(paste);

        help.add(about);

        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(help);

        setJMenuBar(menuBar);

        // Сохранение текста
        save.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();

            if (chooser.showSaveDialog(this)
                    == JFileChooser.APPROVE_OPTION) {

                try (PrintWriter writer =
                             new PrintWriter(chooser.getSelectedFile())) {
                    writer.print(area.getText());
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(
                            this, "Save error");
                }
            }
        });

        // Обработка пунктов меню
        exit.addActionListener(e -> dispose());

        copy.addActionListener(e -> area.copy());
        cut.addActionListener(e -> area.cut());
        paste.addActionListener(e -> area.paste());

        about.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this, "Simple text editor"));

        // Создаем две кнопки
        JButton button1 = new JButton("Button 1");
        JButton button2 = new JButton("Button 2");

        button1.addActionListener(e ->
                area.append("\nButton 1"));

        button2.addActionListener(e ->
                area.setText(""));

        JPanel panel = new JPanel(new GridLayout(1, 2));

        panel.add(button1);
        panel.add(button2);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);

        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        new TextMenu();
    }
}