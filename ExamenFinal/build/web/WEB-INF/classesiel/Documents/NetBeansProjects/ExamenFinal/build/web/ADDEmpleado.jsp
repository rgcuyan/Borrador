<%-- 
    Document   : ADDEmpleado
    Created on : 26/05/2025, 7:57:32 a. m.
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
            <h1>Añadir Usuario</h1>
        </div>
        <div>
            <form action="ControladorEmpleados" method="POST">
                Codigo <br>
                <input type="number" name="codigo"><br>
                Nombre: <br>
                <input type="text" name="nombre"><br>
                Direccion: <br>
                <input type="text" name="direccion"><br>
                Correo Electronico: <br>
                <input type="text" name="correo"><br>
                Fecha: <br>
                <input type="date" name="fecha"><br>
                <input type="submit" name="accion" value="Guardar">
            </form>
        </div>
    </center>
    </body>
</html>
