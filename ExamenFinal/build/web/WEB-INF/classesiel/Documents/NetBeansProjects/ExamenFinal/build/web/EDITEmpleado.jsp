<%-- 
    Document   : EDITEmpleado
    Created on : 26/05/2025, 7:58:28 a. m.
    Author     : Gabriel
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
    <center>
        <div>
            <h1>Actualizar Empleado</h1>
        </div>
        <div>
            <form action="ControladorEmpleados" method="POST">
                Codigo: <br>
                <input type="number" value="${empleado.getCodigo()}" disabled="true">
                <input type="hidden" name="codigo" value="${empleado.getCodigo()}"><br>
                Nombre: <br>
                <input type="text" name="nombre" value="${empleado.getNombre()}"><br>
                Direccion <br>
                <input type="text" name="direccion" value="${empleado.getDireccion()}"><br>
                Correo: <br>
                <input type="text" name="correo" value="${empleado.getCorreo()}"><br>
                Fecha: <br>
                <input type="date" name="fecha" value="${empleado.getFecha()}"><br>
                <input type="submit" name="accion" value="Actualizar">
            </form>
        </div>
    </center>
</body>
</html>
