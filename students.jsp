<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Students</title></head>
<body>
    <h2>Student list</h2>

    <p>Paramètre brut : ${param.name}</p>

    <c:if test="${empty param.name}">
        <p style="color:red;">Le paramètre « name » est manquant.</p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Nom fourni : <c:out value="${param.name}" /></p>
    </c:if>

    <h3>Nombres de 1 à 5</h3>
    <c:forEach var="i" begin="1" end="5">
        <c:out value="${i}" /><c:if test="${i < 5}">, </c:if>
    </c:forEach>

    <c:set var="message" value="Bienvenue à ISIMM" />
    <p>Variable message : <c:out value="${message}" /></p>

    <a href="${pageContext.request.contextPath}/">Back to home</a>
</body>
</html>