<%@page import="java.util.List"%>
<%@page import="modelo.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Usuarios</title>
</head>
<body>

<h2>Usuarios Registrados</h2>

<table border="1">
    <tr>
        <th>Nombre</th>
        <th>Correo</th>
        <th>Password</th>
    </tr>

<%
List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");

if (usuarios != null) {
    for (Usuario u : usuarios) {
%>

<tr>
    <td><%= u.getNombre() %></td>
    <td><%= u.getCorreo() %></td>
    <td><%= u.getPassword() %></td>
</tr>

<%
    }
}
%>

</table>

<br>

<a href="formulario.jsp">Volver</a>

</body>
</html>