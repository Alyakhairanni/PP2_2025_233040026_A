/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modul_5;


import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
/**
 *
 * @author alya khairani
 */



public class TugasKomponenGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Tugas Modul 05 - BorderLayout dengan Aksi");
                frame.setSize(400, 300);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLayout(new BorderLayout());

                JLabel label = new JLabel("Klik tombol di bawah!", JLabel.CENTER);

                //Buat tombol untuk setiap posisi
                JButton btnNorth = new JButton("NORTH");
                JButton btnSouth = new JButton("SOUTH");
                JButton btnEast  = new JButton("EAST");
                JButton btnWest  = new JButton("WEST");
                JButton btnCenter = new JButton("CENTER");

                //ActionListener untuk setiap tombol
                btnNorth.addActionListener(e -> {
                    label.setText("Tombol NORTH diklik!");
                    frame.getContentPane().setBackground(Color.PINK);
                });

                btnSouth.addActionListener(e -> {
                    label.setText("Tombol SOUTH diklik!");
                    frame.getContentPane().setBackground(Color.WHITE);
                });

                btnEast.addActionListener(e -> {
                    label.setText("Tombol EAST diklik!");
                    frame.getContentPane().setBackground(Color.CYAN);
                });

                btnWest.addActionListener(e -> {
                    label.setText("Tombol WEST diklik!");
                    frame.getContentPane().setBackground(Color.LIGHT_GRAY);
                });

                btnCenter.addActionListener(e -> {
                    label.setText("Tombol CENTER diklik!");
                    frame.getContentPane().setBackground(Color.YELLOW);
                });

                //Komponen Posisi BorderLayout
                frame.add(label, BorderLayout.NORTH);
                frame.add(btnSouth, BorderLayout.SOUTH);
                frame.add(btnEast, BorderLayout.EAST);
                frame.add(btnWest, BorderLayout.WEST);
                frame.add(btnCenter, BorderLayout.CENTER);

                frame.setVisible(true);
            }
        });
    }
}
