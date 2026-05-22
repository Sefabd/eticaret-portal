<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Java E-Ticaret Portalı</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .product-card { height: 100%; transition: transform 0.2s; }
        .product-card:hover { transform: scale(1.02); box-shadow: 0 4px 15px rgba(0,0,0,0.1); }
        .product-img { height: 200px; object-fit: contain; padding: 10px; }
    </style>
</head>
<body class="bg-light">

    <nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/home">E-Ticaret</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                <c:choose>
                    <c:when test="${not empty sessionScope.loggedInUser}">
                        <li class="nav-item">
                            <a class="nav-link text-warning" href="#">Merhaba, ${sessionScope.loggedInUser.fullName}</a>
                        </li>
                        
                        <c:if test="${sessionScope.loggedInUser.role == 'ADMIN'}">
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/admin/dashboard">🛠️ Yönetici Paneli</a>
                            </li>
                        </c:if>
                        
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/cart">🛒 Sepetim</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/order">📦 Siparişlerim</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link text-danger fw-bold" href="${pageContext.request.contextPath}/logout">Çıkış Yap</a>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/cart">🛒 Sepetim</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/login">Giriş Yap</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/register">Kayıt Ol</a>
                        </li>
                    </c:otherwise>
                </c:choose>
            </ul>
            </div>
        </div>
    </nav>

    <div class="container">
        <div class="row">
            
            <div class="col-md-3 mb-4">
                <div class="list-group">
                    <div class="list-group-item bg-primary text-white fw-bold">Kategoriler</div>
                    
                    <a href="${pageContext.request.contextPath}/home" 
                       class="list-group-item list-group-item-action ${empty selectedCategory ? 'active' : ''}">
                       Tüm Ürünler
                    </a>
                    
                    <c:forEach var="category" items="${categories}">
                        <a href="${pageContext.request.contextPath}/home?categoryId=${category.id}" 
                           class="list-group-item list-group-item-action ${selectedCategory == category.id ? 'active' : ''}">
                            ${category.name}
                        </a>
                    </c:forEach>
                </div>
            </div>

            <div class="col-md-9">
                <div class="row row-cols-1 row-cols-md-3 g-4">
                    <c:forEach var="product" items="${products}">
                        <div class="col">
                            <div class="card product-card">
                                <c:choose>
                                    <c:when test="${not empty product.imageUrl}">
                                        <img src="${product.imageUrl}" class="card-img-top product-img" alt="${product.name}">
                                    </c:when>
                                    <c:otherwise>
                                        <img src="https://via.placeholder.com/200" class="card-img-top product-img" alt="Görsel Yok">
                                    </c:otherwise>
                                </c:choose>
                                
                                <div class="card-body d-flex flex-column">
                                    <h5 class="card-title">${product.name}</h5>
                                    <p class="card-text text-muted small">${product.description}</p>
                                    
                                    <h4 class="text-primary mt-auto">
                                        <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₺" maxFractionDigits="2"/>
                                    </h4>
                                    
                                    <p class="mb-2">
                                        <c:choose>
                                            <c:when test="${product.stock > 0}">
                                                <span class="badge bg-success">Stokta: ${product.stock} adet</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-danger">Stokta Yok</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </p>
                                    
                                    <div class="d-grid gap-2 mt-2">
                                       <a href="${pageContext.request.contextPath}/product?id=${product.getId()}" class="btn btn-outline-secondary btn-sm w-100 mb-2">Detay İncele</a>
                                        
                                        <c:choose>
                                            <c:when test="${product.stock > 0}">
                                                <a href="${pageContext.request.contextPath}/cart?action=add&id=${product.getId()}" class="btn btn-primary btn-sm">Sepete Ekle</a>
                                            </c:when>
                                            <c:otherwise>
                                                <button class="btn btn-secondary btn-sm" disabled>Tükendi</button>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                    
                    <c:if test="${empty products}">
                        <div class="col-12">
                            <div class="alert alert-warning">Şu an sistemde aktif ürün bulunmamaktadır.</div>
                        </div>
                    </c:if>
                    
                </div>
            </div>

        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>