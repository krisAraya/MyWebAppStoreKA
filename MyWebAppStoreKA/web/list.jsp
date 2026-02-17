<%@ page import="com.dao.crus.ProductDAO, modelStore.pck.myapp.Product, java.util.ArrayList" %>
<html>
<head>
    <title>Lista de Productos</title>
</head>
<body>

<h2>Productos Registrados</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Stock</th>
    </tr>

<%
    ProductDAO dao = new ProductDAO();
    ArrayList<Product> lista = dao.listar();

    for (Product p : lista) {
%>
    <tr>
        <td><%= p.id %></td>
        <td><%= p.nombre %></td>
        <td><%= p.precio %></td>
        <td><%= p.stock %></td>
    </tr>
<%
    }
%>

</table>

<br>
<a href="index.html">Volver</a>

</body>
</html>