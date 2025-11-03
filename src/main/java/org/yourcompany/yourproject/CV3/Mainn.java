package org.yourcompany.CV3;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Mainn {
    public static void main(String[] args) {
        // Create a JFrame
        JFrame frame = new JFrame("Simple Swing App");

        // Set the default close operation
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the size of the frame
        frame.setSize(300, 200);

        // Create a JPanel to hold components
        JPanel panel = new JPanel();

        // Create a button
        JButton button = new JButton("Click Me!");

        // NEW CODE
        // Create a JMenuBar
        JMenuBar menuBar = new JMenuBar();

        // Create a JMenu
        JMenu fileMenu = new JMenu("File");

        JMenu helpMenu = new JMenu("Help");

        JMenu editMenu = new JMenu("Edit");

        JMenu viewMenu = new JMenu("View");

        // Create JMenuItems
        JMenuItem newItem = new JMenuItem("New");
        JMenuItem openItem = new JMenuItem("Open");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem loadItem = new JMenuItem("Load");
        JMenuItem exitItem = new JMenuItem("Exit", new ImageIcon("exit.png")); // Add an icon

        // Add JMenuItems to the File menu
        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator(); // Add a separator
        fileMenu.add(exitItem);
        editMenu.add(saveItem);
        editMenu.add(loadItem);
        viewMenu.add(openItem);

        // Create a submenu
        JMenu subMenu = new JMenu("Recent Files");
        JMenuItem file1 = new JMenuItem("File 1");
        JMenuItem file2 = new JMenuItem("File 2");
        JMenuItem file3 = new JMenuItem("File 3");
        subMenu.add(file1);
        subMenu.add(file2);
        subMenu.add(file3);
        fileMenu.add(subMenu);

        // Create a submenu
        JMenu subMenuu = new JMenu("Zoommenu");
        JMenuItem zoom1 = new JMenuItem("Zoom 1");
        JMenuItem zoom2 = new JMenuItem("Zoom 2");
        JMenuItem zoom3 = new JMenuItem("Zoom 3");
        subMenuu.add(zoom1);
        subMenuu.add(zoom2);
        subMenuu.add(zoom3);
        viewMenu.add(subMenuu);

        // Add the File menu to the JMenuBar
        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        menuBar.add(editMenu);
        menuBar.add(viewMenu);
        // Set the JMenuBar for the JFrame
        frame.setJMenuBar(menuBar);

        // Create a JTextArea to display content
        JTextArea textArea = new JTextArea();
        frame.add(new JScrollPane(textArea));
        
        
        // Create a JPopupMenu
        
        JPopupMenu popupMenu = new JPopupMenu("Pop");
        JMenuItem cutItem = new JMenuItem("Cut");
        JMenuItem copyItem = new JMenuItem("Copy");
        JMenuItem pasteItem = new JMenuItem("Paste");
        helpMenu.add(popupMenu);
        popupMenu.add(cutItem);

        // NEW CODE END

        // Add an ActionListener to the button
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Show a message dialog when the button is clicked
                JOptionPane.showMessageDialog(frame, "Button Clicked!");
            }
        });

        // Add the button to the panel
        panel.add(button);
        // Add the panel to the frame
        frame.add(panel);
        // Set the frame to be visible
        frame.setVisible(true);
    }
}
