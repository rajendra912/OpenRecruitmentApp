/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author ASUS
 */
import Model.Kandidat;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import koneksi.KoneksiDB;

public class KandidatDAO {
    private Connection conn;

    public KandidatDAO() {
        // Mengambil koneksi dari class Singleton yang sudah kita buat sebelumnya
        this.conn = KoneksiDB.getConnection();
    }

    // CREATE
    public boolean insert(Kandidat kandidat) {
        String sql = "INSERT INTO tb_kandidat (nim, nama_lengkap, jurusan) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, kandidat.getNim());
            stmt.setString(2, kandidat.getNama_lengkap());
            stmt.setString(3, kandidat.getJurusan());
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            System.err.println("Gagal insert data: " + e.getMessage());
            return false;
        }
    }

    // READ
    public List<Kandidat> getAll() {
        List<Kandidat> listKandidat = new ArrayList<>();
        String sql = "SELECT * FROM tb_kandidat";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                listKandidat.add(new Kandidat(
                    rs.getString("nim"),
                    rs.getString("nama_lengkap"),
                    rs.getString("jurusan")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data: " + e.getMessage());
        }
        return listKandidat;
    }

    // UPDATE
    public boolean update(Kandidat kandidat) {
        String sql = "UPDATE tb_kandidat SET nama_lengkap=?, jurusan=? WHERE nim=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, kandidat.getNamaLengkap());
            stmt.setString(2, kandidat.getJurusan());
            stmt.setString(3, kandidat.getNim());
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            System.err.println("Gagal update data: " + e.getMessage());
            return false;
        }
    }

    // DELETE (Akan memicu Cascade Delete di tb_seleksi)
    public boolean delete(String nim) {
        String sql = "DELETE FROM tb_kandidat WHERE nim=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nim);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            System.err.println("Gagal delete data: " + e.getMessage());
            return false;
        }
    }
}
