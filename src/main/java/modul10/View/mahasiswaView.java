package modul10.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class mahasiswaView extends JFrame {
    // Komponen Input 
    public JTextField txtNama = new JTextField();
    public JTextField txtNIM = new JTextField();
    public JTextField txtJurusan = new JTextField();
    public JTextField txtCari = new JTextField(15);
    
    // Tombol 
    public JButton btnSimpan = new JButton("Simpan");
    public JButton btnEdit = new JButton("Edit");
    public JButton btnHapus = new JButton("Hapus");
    public JButton btnClear = new JButton("Clear");
    public JButton btnCari = new JButton("Cari");
    
    public JTable tableMahasiswa;
    public DefaultTableModel model;

    public mahasiswaView() {
        setTitle("Aplikasi CRUD Mahasiswa MVC");
        setSize(700, 500); 
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel Input
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10)); //
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelForm.add(new JLabel("Nama:")); panelForm.add(txtNama);
        panelForm.add(new JLabel("NIM:")); panelForm.add(txtNIM);
        panelForm.add(new JLabel("Jurusan:")); panelForm.add(txtJurusan);

        // Panel Tombol & Cari 
        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.add(btnSimpan); panelTombol.add(btnEdit);
        panelTombol.add(btnHapus); panelTombol.add(btnClear);
        panelTombol.add(new JLabel("Cari Nama:")); panelTombol.add(txtCari);
        panelTombol.add(btnCari);

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);
        add(panelAtas, BorderLayout.NORTH);

        // Tabel
        model = new DefaultTableModel(new Object[]{"No", "Nama", "NIM", "Jurusan"}, 0);
        tableMahasiswa = new JTable(model);
        add(new JScrollPane(tableMahasiswa), BorderLayout.CENTER);
    }
}