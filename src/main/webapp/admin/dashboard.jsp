<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:if test="${empty sessionScope.loggedInUser or sessionScope.loggedInUser.role != 'ADMIN'}">
    <c:redirect url="/login"/>
</c:if>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>Yönetici Paneli - E-Ticaret</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

    <nav class="navbar navbar-expand-lg navbar-dark bg-danger mb-4">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/admin/dashboard">🛠️ Yönetici Paneli</a>
            <div class="collapse navbar-collapse">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item"><a class="nav-link text-white" href="${pageContext.request.contextPath}/home" target="_blank">Siteyi Gör</a></li>
                    <li class="nav-item"><span class="nav-link text-white">Hoş geldin, ${sessionScope.loggedInUser.fullName}</span></li>
                    <li class="nav-item"><a class="nav-link text-white" href="${pageContext.request.contextPath}/login">Çıkış</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container-fluid">
        <div class="row">
            <div class="col-md-2 mb-4">
                <div class="list-group shadow-sm">
                    <a href="${pageContext.request.contextPath}/admin/dashboard" class="list-group-item list-group-item-action active">📊 Özet Panel</a>
                    <a href="${pageContext.request.contextPath}/admin/categories" class="list-group-item list-group-item-action">📁 Kategoriler</a>
                    <a href="${pageContext.request.contextPath}/admin/products" class="list-group-item list-group-item-action">📦 Ürünler</a>
                    <a href="${pageContext.request.contextPath}/admin/orders" class="list-group-item list-group-item-action">🛒 Siparişler</a>
                    <a href="${pageContext.request.contextPath}/admin/users" class="list-group-item list-group-item-action">👥 Kullanıcılar</a>
                </div>
            </div>

            <div class="col-md-10">
                <h3 class="mb-4">Sistem Özeti</h3>
                <div class="row g-3 text-white">
                    <div class="col-md-3">
                        <div class="card bg-primary text-center h-100 shadow-sm">
                            <div class="card-body">
                                <h5>Kategoriler</h5>
                                <h2>${totalCategories}</h2>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="card bg-success text-center h-100 shadow-sm">
                            <div class="card-body">
                                <h5>Ürünler</h5>
                                <h2>${totalProducts}</h2>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="card bg-warning text-dark text-center h-100 shadow-sm">
                            <div class="card-body">
                                <h5>Siparişler</h5>
                                <h2>${totalOrders}</h2>
                                <small>(${pendingOrders} Bekleyen)</small>
                            </div>
                        </div>
                    </div>
                    <div class="col-md-3">
                        <div class="card bg-info text-center h-100 shadow-sm">
                            <div class="card-body">
                                <h5>Kullanıcılar</h5>
                                <h2>${totalUsers}</h2>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

</body>
</html>