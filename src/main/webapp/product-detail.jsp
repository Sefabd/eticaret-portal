<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>${product.name} - Detay</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <nav class="navbar navbar-dark bg-dark mb-5">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/home">⬅ Ana Sayfaya Dön</a>
        </div>
    </nav>

    <div class="container">
        <div class="card shadow border-0">
            <div class="row g-0">
                
                <div class="col-md-5 d-flex align-items-center justify-content-center p-4 bg-white">
                    <c:choose>
                        <c:when test="${not empty product.imageUrl}">
                            <img src="${product.imageUrl}" class="img-fluid rounded" alt="${product.name}" style="max-height: 450px; object-fit: contain;">
                        </c:when>
                        <c:otherwise>
                            <img src="https://via.placeholder.com/400" class="img-fluid rounded" alt="Görsel Yok">
                        </c:otherwise>
                    </c:choose>
                </div>

                <div class="col-md-7">
                    <div class="card-body p-5">
                        <h2 class="card-title fw-bold mb-3">${product.name}</h2>
                        <hr>
                        <p class="text-muted fs-5 mb-4" style="min-height: 100px;">
                            ${not empty product.description ? product.description : 'Bu ürün için henüz bir açıklama girilmemiştir.'}
                        </p>
                        
                        <h1 class="text-primary fw-bold mb-4">
                            <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₺" maxFractionDigits="2"/>
                        </h1>
                        
                        <div class="mb-5">
                            <c:choose>
                                <c:when test="${product.stock > 10}">
                                    <span class="badge bg-success fs-6 px-3 py-2">Stokta: ${product.stock} adet var</span>
                                </c:when>
                                <c:when test="${product.stock > 0}">
                                    <span class="badge bg-warning text-dark fs-6 px-3 py-2">Son ${product.stock} adet! (Kritik Stok)</span>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge bg-danger fs-6 px-3 py-2">Tükendi</span>
                                </c:otherwise>
                            </c:choose>
                        </div>

                        <div class="d-grid gap-2 d-md-flex">
                            <c:choose>
                                <c:when test="${product.stock > 0}">
                                    <a href="${pageContext.request.contextPath}/cart?action=add&id=${product.id}" class="btn btn-primary btn-lg px-5">🛒 Sepete Ekle</a>
                                </c:when>
                                <c:otherwise>
                                    <button class="btn btn-secondary btn-lg px-5" disabled>Stokta Yok</button>
                                </c:otherwise>
                            </c:choose>
                        </div>

                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>