/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modul_5;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
/**
 *
 * @author alya khairani
 */

public class Latihan1 {
    public static void main(String[] args) {
        // Menjalankan kode GUI di Event Dispatch Thread (EDT)
        // Ini adalah praktik terbaik untuk menghindari masalah thread
        // Akan dijelaskan lebih detail nanti
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // 1. Buat objek JFrame
                JFrame frame = new JFrame("Jendela Pertamaku");

                // 2. Atur ukuran jendela (lebar 400, tinggi 300)
                frame.setSize(400, 300);

                // 3. Atur aksi saat tombol close (X) ditekan
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                // 4. Buat jendela terlihat
                frame.setVisible(true);
            }
        });
    }
}

