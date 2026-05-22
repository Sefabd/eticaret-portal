package com.eticaret.dao;

import com.eticaret.model.CartItem;
import com.eticaret.model.Order;
import com.eticaret.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // Transaction kullanarak Sipariş Oluşturma (Sipariş, Detaylar ve Stok Düşümü)
    public boolean createOrder(Order order, List<CartItem> cartItems) {
        Connection conn = null;
        boolean isSuccess = false;
        
        String orderQuery = "INSERT INTO orders (user_id, total_amount, status) VALUES (?, ?, ?)";
        String orderItemQuery = "INSERT INTO order_items (order_id, product_id, quantity, unit_price, subtotal) VALUES (?, ?, ?, ?, ?)";
        String stockUpdateQuery = "UPDATE products SET stock = stock - ? WHERE id = ?";

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Transaction başlat

            // 1. Siparişi (orders) ekle ve oluşan sipariş ID'sini al
            PreparedStatement orderPst = conn.prepareStatement(orderQuery, Statement.RETURN_GENERATED_KEYS);
            orderPst.setInt(1, order.getUserId());
            orderPst.setDouble(2, order.getTotalAmount());
            orderPst.setString(3, "Beklemede"); // Varsayılan durum
            orderPst.executeUpdate();

            ResultSet rs = orderPst.getGeneratedKeys();
            int generatedOrderId = 0;
            if (rs.next()) {
                generatedOrderId = rs.getInt(1);
            }

            // 2. Sepetteki ürünleri (order_items) ekle ve stokları (products) güncelle
            PreparedStatement orderItemPst = conn.prepareStatement(orderItemQuery);
            PreparedStatement stockPst = conn.prepareStatement(stockUpdateQuery);

            for (CartItem item : cartItems) {
                // Order_items için verileri ayarla
                orderItemPst.setInt(1, generatedOrderId);
                orderItemPst.setInt(2, item.getProduct().getId());
                orderItemPst.setInt(3, item.getQuantity());
                orderItemPst.setDouble(4, item.getProduct().getPrice());
                orderItemPst.setDouble(5, item.getSubTotal());
                orderItemPst.addBatch(); // Toplu işlem için kuyruğa ekle

                // Ürün stoğu için verileri ayarla
                stockPst.setInt(1, item.getQuantity());
                stockPst.setInt(2, item.getProduct().getId());
                stockPst.addBatch();
            }

            orderItemPst.executeBatch(); // Kuyruktaki kayıtları çalıştır
            stockPst.executeBatch();     // Kuyruktaki stok güncellemelerini çalıştır

            conn.commit(); // Tüm işlemler başarılıysa veritabanına kaydet (Transaction bitiş)
            isSuccess = true;

        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback(); // Hata olursa hiçbir işlemi kaydetme, geri al
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
        return isSuccess;
    }

    // Kullanıcının kendi siparişlerini listeleme (Siparişlerim sayfası)
    public List<Order> getOrdersByUserId(int userId) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setInt(1, userId);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    // Admin Paneli için tüm siparişleri listeleme
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT * FROM orders ORDER BY order_date DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query);
             ResultSet rs = pst.executeQuery()) {
            
            while (rs.next()) {
                Order order = new Order();
                order.setId(rs.getInt("id"));
                order.setUserId(rs.getInt("user_id"));
                order.setOrderDate(rs.getTimestamp("order_date"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    // Admin: Sipariş durumunu güncelle (Örn: Beklemede -> Kargoya Verildi)
    public boolean updateOrderStatus(int orderId, String status) {
        String query = "UPDATE orders SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            
            pst.setString(1, status);
            pst.setInt(2, orderId);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}