/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Model.Divisi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author ASUS
 */
public class DivisiDAO {
    private Connection conn;

    public DivisiDAO() {
        this.conn = koneksi.KoneksiDB.getConnection();
    }

    public boolean insert(Divisi divisi) {
        String sql = "INSERT INTO tb_divisi (nama_divisi, kuota) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, divisi.getNamaDivisi());
            stmt.setInt(2, divisi.getKuota());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace(); return false;
        }
    }

    public List<Divisi> getAll() {
        List<Divisi> list = new ArrayList<>();
        try (PreparedStatement stmt = conn.prepareStatement("SELECT * FROM tb_divisi");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new Divisi(rs.getInt("id_divisi"), rs.getString("nama_divisi"), rs.getInt("kuota")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    public boolean update(Divisi divisi) {
        String sql = "UPDATE tb_divisi SET nama_divisi=?, kuota=? WHERE id_divisi=?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, divisi.getNamaDivisi());
            stmt.setInt(2, divisi.getKuota());
            stmt.setInt(3, divisi.getIdDivisi());
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace(); return false;
        }
    }

    public boolean delete(int idDivisi) {
        try (PreparedStatement stmt = conn.prepareStatement("DELETE FROM tb_divisi WHERE id_divisi=?")) {
            stmt.setInt(1, idDivisi);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) { e.printStackTrace(); return false; }
    }
}
