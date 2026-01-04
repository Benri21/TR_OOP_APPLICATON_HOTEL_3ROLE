/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Palette;

import javax.swing.*;
import java.awt.*;

public class TestRounded {
    public static void main(String[] args) {
        JFrame frame = new JFrame("RoundedPanel Test");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(null); // pakai setBounds

        RoundedPanel panel = new RoundedPanel(30); // radius 30
        panel.setBackground(new Color(52, 152, 219));
        panel.setBounds(50, 50, 200, 100);
        panel.setLayout(new BorderLayout());

        JLabel label = new JLabel("Total Kamar", SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(label, BorderLayout.CENTER);

        frame.add(panel);
        frame.setVisible(true);
    }
}

