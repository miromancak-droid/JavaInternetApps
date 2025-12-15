package org.yourcompany.CV7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingAppExample extends JFrame {

    public SwingAppExample() {
        setTitle("Swing App Example");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        
        JTextField textField1 = new JTextField(15); 
        textField1.setToolTipText("Sem napíšte vaše meno");
        add(textField1);

        
        JTextField textField2 = new JTextField(15);
        textField2.setToolTipText("Sem napíšte vaše priezvisko");
        add(textField2);

        
        JLabel label1 = new JLabel("Vyberte váš titul:");
        add(label1);

        
        String[] tituly = {"Mr.", "Ms.", "M.Eng.","MSc.", "Ing.", "Bc.", "Doc.", "prof.", "Dr.", "RNDr."};
        JComboBox<String> comboBox1 = new JComboBox<>(tituly);
        add(comboBox1);

        // Model pre JList (umožní dynamicky pridávať a odoberať položky)
        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> nameList = new JList<>(listModel);
        nameList.setVisibleRowCount(5);
        nameList.setFixedCellWidth(250);
        add(new JScrollPane(nameList));

        // Tlačidlo "Uložiť" - pridá celé meno s oslovením do zoznamu
        JButton button1 = new JButton("Uložiť");
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String meno = textField1.getText().trim();
                String priezvisko = textField2.getText().trim();
                String titul = (String) comboBox1.getSelectedItem();

                if (!meno.isEmpty() && !priezvisko.isEmpty()) {
                    String celeMeno = titul + " " + meno + " " + priezvisko;
                    listModel.addElement(celeMeno); // pridanie do zoznamu
                    textField1.setText(""); // vymaže pole mena
                    textField2.setText(""); // vymaže pole priezviska
                } else {
                    JOptionPane.showMessageDialog(SwingAppExample.this, "Prosím, vyplňte meno aj priezvisko!");
                }
            }
        });
        add(button1);

        
        JButton button2 = new JButton("Vymazať aktuálne");
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = nameList.getSelectedIndex();
                if (selectedIndex != -1) {
                    listModel.remove(selectedIndex);
                } else {
                    JOptionPane.showMessageDialog(SwingAppExample.this, "Nie je vybraná žiadna položka!");
                }
            }
        });
        add(button2);

        
        JButton button3 = new JButton("Vymazať celý zoznam");
        button3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listModel.clear();
            }
        });
        add(button3);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SwingAppExample());
    }
}
