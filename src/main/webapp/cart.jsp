<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="tr">
<head>
    <meta charset="UTF-8">
    <title>Sepetim - E-Ticaret</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <nav class="navbar navbar-dark bg-dark mb-4">
        <div class="container">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/home">⬅ Alışverişe Devam Et</a>
        </div>
    </nav>

    <div class="container">
        <h3 class="mb-4">Alışveriş Sepetiniz</h3>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <c:choose>
            <c:when test="${empty sessionScope.cart}">
                <div class="alert alert-info text-center">
                    Sepetinizde henüz ürün bulunmamaktadır.
                </div>
            </c:when>
            <c:otherwise>
                <div class="card shadow-sm">
                    <div class="card-body">
                        <table class="table align-middle">
                            <thead>
                                <tr>
                                    <th>Ürün</th>
                                    <th>Birim Fiyat</th>
                                    <th>Adet</th>
                                    <th>Ara Toplam</th>
                                    <th>İşlem</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:set var="genelToplam" value="0" />
                                
                                <c:forEach var="item" items="${sessionScope.cart}">
                                    <tr>
                                        <td>${item.product.name}</td>
                                        <td>
                                            <fmt:formatNumber value="${item.product.price}" type="currency" currencySymbol="₺"/>
                                        </td>
                                        <td>
                                            <form action="${pageContext.request.contextPath}/cart" method="post" class="d-flex align-items-center">
                                                <input type="hidden" name="productId" value="${item.product.id}">
                                                <input type="number" name="quantity" value="${item.quantity}" min="1" max="${item.product.stock}" class="form-control form-control-sm w-50 me-2" required>
                                                <button type="submit" class="btn btn-sm btn-outline-primary">Güncelle</button>
                                            </form>
                                        </td>
                                        <td>
                                            <fmt:formatNumber value="${item.subTotal}" type="currency" currencySymbol="₺"/>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/cart?action=remove&id=${item.product.id}" class="btn btn-sm btn-danger">Sil</a>
                                        </td>
                                    </tr>
                                    <c:set var="genelToplam" value="${genelToplam + item.subTotal}" />
                                </c:forEach>
                            </tbody>
                            <tfoot>
                                <tr>
                                    <td colspan="3" class="text-end fw-bold">Genel Toplam:</td>
                                    <td colspan="2" class="fw-bold text-success fs-5">
                                        <fmt:formatNumber value="${genelToplam}" type="currency" currencySymbol="₺"/>
                                    </td>
                                </tr>
                            </tfoot>
                        </table>
                        
                        <div class="d-flex justify-content-end mt-3">
                            <form action="${pageContext.request.contextPath}/order" method="post">
                                <button type="submit" class="btn btn-success btn-lg">Siparişi Tamamla</button>
                            </form>
                        </div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

</body>
</html>