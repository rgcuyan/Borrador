<%-- 
    Document   : READEmpleados
    Created on : 26/05/2025, 7:34:33 a. m.
    Author     : Gabriel
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <center>
        <h1>Empleados</h1>
        <form action="ControladorEmpleados" method="POST">
            <button type="submit" name="accion" value="Listar">Listar</button>
            <button type="submit" name="accion" value="Nuevo">Nuevo</button>
        </form>
    </center>

    <center>
        <table>
            <thead>
                <tr>
                    <th>Codigo Empleado</th>
                    <th>Nombre</th>
                    <th>Direccion</th>
                    <th>Correo Electronico</th>
                    <th>Fecha</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="datos" items="${datos}">
                    <tr>
                        <td>${datos.codigo}</td>
                        <td>${datos.nombre}</td>
                        <td>${datos.direccion}</td>
                        <td>${datos.correo}</td>
                        <td>${datos.fecha}</td>
                        <td>
                            <form action="ControladorEmpleados" method="POST">
                                <input type="hidden" name="codigo" value="${datos.codigo}">
                                <button type="submit" name="accion" value="Editar">Editar</button>
                                <button type="submit" name="accion" value="Eliminar">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </center>
</body>
</html>
