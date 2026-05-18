package lab9;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Task1 extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField1; // Опір
    private JTextField textField2; // Напруга
    private JTextField textField3; // Сила струму

    public Task1() {
        setTitle("Закон Ома - Базове завдання");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 350, 220);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null); // Абсолютне позиціювання
        setContentPane(contentPane);

        JLabel label1 = new JLabel("Опір (R)");
        label1.setBounds(40, 30, 80, 20);
        textField1 = new JTextField();
        textField1.setBounds(150, 30, 150, 20);

        JLabel label2 = new JLabel("Напруга (U)");
        label2.setBounds(40, 60, 80, 20);
        textField2 = new JTextField();
        textField2.setBounds(150, 60, 150, 20);

        JLabel label3 = new JLabel("Сила струму (I)");
        label3.setBounds(40, 90, 100, 20);
        textField3 = new JTextField();
        textField3.setBounds(150, 90, 150, 20);
        textField3.setEditable(false); // Ввід заборонено для результату

        contentPane.add(label1);
        contentPane.add(textField1);
        contentPane.add(label2);
        contentPane.add(textField2);
        contentPane.add(label3);
        contentPane.add(textField3);

        JButton btnCalculate = new JButton("Обчислити");
        btnCalculate.setBounds(150, 120, 150, 30);
        contentPane.add(btnCalculate);

        // Обробник натискання кнопки
        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double r = Double.parseDouble(textField1.getText());
                    double u = Double.parseDouble(textField2.getText());
                    double i = u / r;
                    textField3.setText(String.format("%.4f", i));
                } catch (NumberFormatException ex) {
                    textField3.setText("Помилка вводу");
                }
            }
        });

        setVisible(true);
    }
}