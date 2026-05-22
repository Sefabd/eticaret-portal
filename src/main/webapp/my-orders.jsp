<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>Siparişlerim - E-Ticaret</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <nav class="navbar navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/home">⬅ Ana Sayfaya Dön</a>
        </div>
    </nav>

    <div class="container">
        <h3 class="mb-4">Geçmiş Siparişleriniz</h3>
        
        <c:if test="${param.success == 'true'}">
            <div class="alert alert-success">Tebrikler! Siparişiniz başarıyla oluşturuldu. [cite: 59]</div>
        </c:if>

        <c:choose>
            <c:when test="${empty myOrders}">
                <div class="alert alert-info">Henüz bir siparişiniz bulunmamaktadır.</div>
            </c:when>
            <c:otherwise>
                <div class="table-responsive">
                    <table class="table table-striped table-hover shadow-sm bg-white">
                        <thead class="table-dark">
                            <tr>
                                <th>Sipariş No</th>
                                <th>Tarih</th>
                                <th>Toplam Tutar</th>
                                <th>Durum</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="order" items="${myOrders}">
                                <tr>
                                    <td>#${order.id}</td>
                                    <td>
                                        <fmt:formatDate value="${order.orderDate}" pattern="dd.MM.yyyy HH:mm"/>
                                    </td>
                                    <td>
                                        <fmt:formatNumber value="${order.totalAmount}" type="currency" currencySymbol="₺"/>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${order.status == 'Beklemede'}">
                                                <span class="badge bg-warning text-dark">${order.status}</span>
                                            </c:when>
                                            <c:when test="${order.status == 'Hazırlanıyor'}">
                                                <span class="badge bg-info text-dark">${order.status}</span>
                                            </c:when>
                                            <c:when test="${order.status == 'Kargoya Verildi'}">
                                                <span class="badge bg-primary">${order.status}</span>
                                            </c:when>
                                            <c:when test="${order.status == 'Tamamlandı'}">
                                                <span class="badge bg-success">${order.status}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-secondary">${order.status}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

</body>
</html>