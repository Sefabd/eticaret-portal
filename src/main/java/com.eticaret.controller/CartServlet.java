package com.eticaret.controller;

import com.eticaret.dao.ProductDAO;
import com.eticaret.model.CartItem;
import com.eticaret.model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        
        // Session'da sepet yoksa yeni bir boş sepet (Liste) oluştur
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }

        // URL'den gelen 'action' parametresine göre işlem yap (ekle, sil, vb.)
        if (action != null) {
            int productId = Integer.parseInt(request.getParameter("id"));
            
            if (action.equals("add")) {
                Product product = productDAO.getProductById(productId);
                if (product != null && product.getStock() > 0) {
                    // Ürün zaten sepette var mı kontrol et
                    boolean exists = false;
                    for (CartItem item : cart) {
                        if (item.getProduct().getId() == productId) {
                            // Varsa adetini 1 artır (stok sınırını aşmamak şartıyla)
                            if (item.getQuantity() < product.getStock()) {
                                item.setQuantity(item.getQuantity() + 1);
                            }
                            exists = true;
                            break;
                        }
                    }
                    // Yoksa sepete yeni ürün olarak ekle
                    if (!exists) {
                        cart.add(new CartItem(product, 1));
                    }
                }
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
                
            } else if (action.equals("remove")) {
                // Sepetten ürünü sil
                cart.removeIf(item -> item.getProduct().getId() == productId);
                response.sendRedirect(request.getContextPath() + "/cart");
                return;
            }
        }

        // Eğer action yoksa (sadece /cart adresine girildiyse) sepet sayfasını göster
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    }

    // Sepet sayfasından adet güncellemesi (Form) geldiğinde
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        
        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        
        if (cart != null) {
            for (CartItem item : cart) {
                if (item.getProduct().getId() == productId) {
                    // Stok miktarını aşmadığından emin ol
                    if (quantity > 0 && quantity <= item.getProduct().getStock()) {
                        item.setQuantity(quantity);
                    }
                    break;
                }
            }
        }
        response.sendRedirect(request.getContextPath() + "/cart");
    }
}