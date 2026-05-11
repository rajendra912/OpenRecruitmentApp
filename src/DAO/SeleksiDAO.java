/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import koneksi.KoneksiDB;
import Model.Seleksi;
/**
 *
 * @author pc
 */
public class SeleksiDAO {
    
    private Connection connection;
    
    // Constructor untuk memanggil koneksi database
    public SeleksiDAO() {
        connection = KoneksiDB.getConnection();
    }
    
    // READ: Fungsi untuk mengambil semua data dari tabel tb_seleksi
    public List<Seleksi> getAll() {
        List<Seleksi> listSeleksi = new ArrayList<>();
        String sql = "SELECT * FROM tb_seleksi";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Seleksi s = new Seleksi();
                s.setIdSeleksi(rs.getInt("id_seleksi"));
                s.setNim(rs.getString("nim"));
                s.setIdDivisi(rs.getInt("id_divisi"));
                s.setNamaPewawancara(rs.getString("nama_pewawancara"));
                s.setSkor(rs.getInt("skor"));
                s.setStatusAkhir(rs.getString("status_akhir"));
                
                listSeleksi.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Error tampil data seleksi: " + e.getMessage());
        }
        
        return listSeleksi;
    }
    
    // CREATE: Fungsi untuk menyimpan data seleksi baru
    public void insert(Seleksi s) {
        String sql = "INSERT INTO tb_seleksi (nim, id_divisi, nama_pewawancara, skor, status_akhir) VALUES (?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, s.getNim());
            ps.setInt(2, s.getIdDivisi());
            ps.setString(3, s.getNamaPewawancara());
            ps.setInt(4, s.getSkor());
            ps.setString(5, s.getStatusAkhir());
            
            ps.executeUpdate();
            System.out.println("Data seleksi berhasil disimpan!");
        } catch (SQLException e) {
            System.out.println("Error insert data seleksi: " + e.getMessage());
        }
    }
    
    // UPDATE: Fungsi untuk mengubah data seleksi yang sudah ada (misal update skor & status)
    public void update(Seleksi s) {
        String sql = "UPDATE tb_seleksi SET nim=?, id_divisi=?, nama_pewawancara=?, skor=?, status_akhir=? WHERE id_seleksi=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, s.getNim());
            ps.setInt(2, s.getIdDivisi());
            ps.setString(3, s.getNamaPewawancara());
            ps.setInt(4, s.getSkor());
            ps.setString(5, s.getStatusAkhir());
            ps.setInt(6, s.getIdSeleksi());
            
            ps.executeUpdate();
            System.out.println("Data seleksi berhasil diperbarui!");
        } catch (SQLException e) {
            System.out.println("Error update data seleksi: " + e.getMessage());
        }
    }
    
    // DELETE: Fungsi untuk menghapus data seleksi berdasarkan ID
    public void delete(int idSeleksi) {
        String sql = "DELETE FROM tb_seleksi WHERE id_seleksi=?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, idSeleksi);
            
            ps.executeUpdate();
            System.out.println("Data seleksi berhasil dihapus!");
        } catch (SQLException e) {
            System.out.println("Error delete data seleksi: " + e.getMessage());
        }
    }
}