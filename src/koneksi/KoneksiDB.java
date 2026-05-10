/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author pc
 */
public class KoneksiDB {
    
    // Konfigurasi Database
    private static final String URL = "jdbc:mysql://localhost:3306/db_recruitment";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; // Default XAMPP biasanya kosong

    private static Connection connection;

    /**
     * Method Singleton untuk mengambil koneksi database
     * @return Connection
     */
    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Memanggil driver MySQL Connector/J terbaru
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Membuka koneksi ke URL database
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Koneksi Database Berhasil!");
                
            } catch (ClassNotFoundException e) {
                System.err.println("Driver MySQL tidak ditemukan: " + e.getMessage());
            } catch (SQLException e) {
                System.err.println("Gagal terkoneksi ke Database: " + e.getMessage());
            }
        }
        return connection;
    }

    /**
     * Method Main untuk mengetes apakah koneksi sudah benar
     */
    public static void main(String[] args) {
        // Memanggil method getConnection untuk tes jalan
        getConnection();
    }
}