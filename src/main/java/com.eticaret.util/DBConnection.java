package com.eticaret.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // XAMPP MySQL varsayılan ayarları
    private static final String URL = "jdbc:mysql://localhost:3306/eticaret_db?useUnicode=true&characterEncoding=UTF-8";
    private static final String USER = "root"; 
    private static final String PASSWORD = ""; // XAMPP'ta varsayılan şifre boştur

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // MySQL sürücüsünü yükle
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Bağlantıyı kur
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Veritabanı bağlantısı başarılı!");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Sürücüsü bulunamadı!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Veritabanına bağlanırken hata oluştu!");
            e.printStackTrace();
        }
        return connection;
    }
}