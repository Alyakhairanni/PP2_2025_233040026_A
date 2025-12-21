package modul10.controller;

import modul10.Config.koneksiDB;
import modul10.view.mahasiswaView;
import java.sql.*;
import javax.swing.JOptionPane;

public class mahasiswaController {
    private mahasiswaView view;

    public mahasiswaController(mahasiswaView view) {
        this.view = view;
        
        // Listener Tombol
        this.view.btnSimpan.addActionListener(e -> tambahData());
        this.view.btnCari.addActionListener(e -> cariData());
        this.view.btnClear.addActionListener(e -> kosongkanForm());
        this.view.btnHapus.addActionListener(e -> hapusData());
        
        // Listener Klik Tabel
        this.view.tableMahasiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = view.tableMahasiswa.getSelectedRow();
                view.txtNama.setText(view.model.getValueAt(row, 1).toString());
                view.txtNIM.setText(view.model.getValueAt(row, 2).toString());
                view.txtJurusan.setText(view.model.getValueAt(row, 3).toString());
            }
        });

        loadData();
    }

    private void loadData() {
        view.model.setRowCount(0);
        try {
            Connection conn = koneksiDB.configDB();
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery("SELECT * FROM mahasiswa");
            int no = 1;
            while (res.next()) {
                view.model.addRow(new Object[]{no++, res.getString("nama"), res.getString("nim"), res.getString("jurusan")});
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void tambahData() {
        // Latihan 2: Validasi Kosong 
        if (view.txtNama.getText().isEmpty() || view.txtNIM.getText().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Data tidak boleh kosong!");
            return;
        }

        try {
            Connection conn = koneksiDB.configDB();
            
            // Latihan 4: Cek NIM Duplikat
            String sqlCek = "SELECT COUNT(*) FROM mahasiswa WHERE nim = ?";
            PreparedStatement pstCek = conn.prepareStatement(sqlCek);
            pstCek.setString(1, view.txtNIM.getText());
            ResultSet rs = pstCek.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(view, "NIM sudah terdaftar!");
                return;
            }

            // Simpan Data 
            String sql = "INSERT INTO mahasiswa (nama, nim, jurusan) VALUES (?, ?, ?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtNama.getText());
            pst.setString(2, view.txtNIM.getText());
            pst.setString(3, view.txtJurusan.getText());
            pst.execute();
            
            JOptionPane.showMessageDialog(view, "Berhasil Disimpan");
            loadData();
            kosongkanForm();
        } catch (Exception e) { JOptionPane.showMessageDialog(view, e.getMessage()); }
    }

    private void cariData() {
        // Latihan 3: Logika Cari [cite: 404]
        view.model.setRowCount(0);
        try {
            Connection conn = koneksiDB.configDB();
            String sql = "SELECT * FROM mahasiswa WHERE nama LIKE ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, "%" + view.txtCari.getText() + "%");
            ResultSet res = pst.executeQuery();
            int no = 1;
            while (res.next()) {
                view.model.addRow(new Object[]{no++, res.getString("nama"), res.getString("nim"), res.getString("jurusan")});
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void hapusData() {
        try {
            Connection conn = koneksiDB.configDB();
            String sql = "DELETE FROM mahasiswa WHERE nim = ?"; // [cite: 332]
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, view.txtNIM.getText());
            pst.execute();
            JOptionPane.showMessageDialog(view, "Data Berhasil Dihapus");
            loadData();
            kosongkanForm();
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void kosongkanForm() {
        view.txtNama.setText("");
        view.txtNIM.setText("");
        view.txtJurusan.setText("");
    }
}