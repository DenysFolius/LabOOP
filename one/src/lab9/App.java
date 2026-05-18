package lab9;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.FlowLayout;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame mainFrame = new JFrame("Лабораторна робота 12 - Меню");
            mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            mainFrame.setSize(350, 100);
            mainFrame.setLocationRelativeTo(null);
            
            JPanel panel = new JPanel(new FlowLayout());
            
            JButton btnTask1 = new JButton("Завдання 1 (Базове)");
            btnTask1.addActionListener(e -> new Task1());
            
            JButton btnTask2 = new JButton("Завдання 2 (Додаткове)");
            btnTask2.addActionListener(e -> new Task2());
            
            panel.add(btnTask1);
            panel.add(btnTask2);
            mainFrame.add(panel);
            
            mainFrame.setVisible(true);
        });
    }
}