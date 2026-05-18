package lab9;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Task2 extends JFrame {
    private static final long serialVersionUID = 2L;
    private JPanel contentPane;
    private JTextField txtR; // Опір
    private JTextField txtU; // Напруга
    private JTextField txtI; // Сила струму
    private JButton btnCalculate;
    private JButton btnReset;

    public Task2() {
        setTitle("Закон Ома - Обернені задачі");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(150, 150, 350, 250);
        
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblR = new JLabel("Опір (R)");
        lblR.setBounds(40, 30, 80, 20);
        txtR = new JTextField();
        txtR.setBounds(150, 30, 150, 20);

        JLabel lblU = new JLabel("Напруга (U)");
        lblU.setBounds(40, 60, 80, 20);
        txtU = new JTextField();
        txtU.setBounds(150, 60, 150, 20);

        JLabel lblI = new JLabel("Сила струму (I)");
        lblI.setBounds(40, 90, 100, 20);
        txtI = new JTextField();
        txtI.setBounds(150, 90, 150, 20);

        contentPane.add(lblR);
        contentPane.add(txtR);
        contentPane.add(lblU);
        contentPane.add(txtU);
        contentPane.add(lblI);
        contentPane.add(txtI);

        btnCalculate = new JButton("Обчислити");
        btnCalculate.setBounds(150, 130, 150, 30);
        contentPane.add(btnCalculate);

        btnReset = new JButton("Очистити");
        btnReset.setBounds(150, 170, 150, 30);
        contentPane.add(btnReset);

        // Додаємо слухачів для полів, щоб реалізувати автоматичне блокування
        addDocumentListener(txtR);
        addDocumentListener(txtU);
        addDocumentListener(txtI);

        btnCalculate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateMissingValue();
            }
        });

        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resetFields();
            }
        });

        setVisible(true);
    }

    // Слухач змін у текстових полях
    private void addDocumentListener(JTextField textField) {
        textField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { checkFields(); }
            public void removeUpdate(DocumentEvent e) { checkFields(); }
            public void changedUpdate(DocumentEvent e) { checkFields(); }
        });
    }

    // Логіка блокування третього поля
    private void checkFields() {
        boolean rFilled = !txtR.getText().trim().isEmpty();
        boolean uFilled = !txtU.getText().trim().isEmpty();
        boolean iFilled = !txtI.getText().trim().isEmpty();

        int filledCount = (rFilled ? 1 : 0) + (uFilled ? 1 : 0) + (iFilled ? 1 : 0);

        if (filledCount == 2) {
            if (!rFilled) txtR.setEditable(false);
            if (!uFilled) txtU.setEditable(false);
            if (!iFilled) txtI.setEditable(false);
        } else if (filledCount < 2) {
            // Розблоковуємо всі поля, якщо введено менше двох значень
            txtR.setEditable(true);
            txtU.setEditable(true);
            txtI.setEditable(true);
        }
    }

    // Обчислення невідомої величини
    private void calculateMissingValue() {
        try {
            if (!txtR.isEditable()) {
                // Рахуємо опір R = U / I
                double u = Double.parseDouble(txtU.getText());
                double i = Double.parseDouble(txtI.getText());
                txtR.setText(String.format("%.4f", u / i));
            } else if (!txtU.isEditable()) {
                // Рахуємо напругу U = I * R
                double r = Double.parseDouble(txtR.getText());
                double i = Double.parseDouble(txtI.getText());
                txtU.setText(String.format("%.4f", i * r));
            } else if (!txtI.isEditable()) {
                // Рахуємо силу струму I = U / R
                double r = Double.parseDouble(txtR.getText());
                double u = Double.parseDouble(txtU.getText());
                txtI.setText(String.format("%.4f", u / r));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Будь ласка, введіть коректні числові значення.", "Помилка", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Скидання форми до початкового стану
    private void resetFields() {
        txtR.setText("");
        txtU.setText("");
        txtI.setText("");
        txtR.setEditable(true);
        txtU.setEditable(true);
        txtI.setEditable(true);
    }
}