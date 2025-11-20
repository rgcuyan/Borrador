/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controlador;

import Modelo.EmpleadoDAO;
import Modelo.Empleado;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author Gabriel
 */
public class ControladorEmpleados extends HttpServlet {

    EmpleadoDAO dao = new EmpleadoDAO();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        switch (accion) {
            case "Entrar":
                request.getRequestDispatcher("READEmpleados.jsp").forward(request, response);
                break;
            case "Listar":
                ArrayList<Empleado> emp = dao.listar();
                request.setAttribute("datos", emp);
                request.getRequestDispatcher("READEmpleados.jsp").forward(request, response);
                break;
            case "Nuevo":
                request.getRequestDispatcher("ADDEmpleado.jsp").forward(request, response);
                break;
            case "Guardar":
                int codigo = Integer.parseInt(request.getParameter("codigo"));
                String nombre = request.getParameter("nombre");
                String direccion = request.getParameter("direccion");
                String correo = request.getParameter("correo");
                String fechaTxt = request.getParameter("fecha");
                System.out.println(fechaTxt);
                LocalDate localDate = LocalDate.parse(fechaTxt);
                java.sql.Date fecha = java.sql.Date.valueOf(localDate);
                Empleado emp1 = new Empleado(codigo, nombre, direccion, correo, fecha);
                dao.agregarEmpleado(emp1);
                request.setAttribute("listado", dao.listar());
                request.getRequestDispatcher("ControladorEmpleados?accion=Listar").forward(request, response);
                break;
            case "Editar":
                int codigo2 = Integer.parseInt(request.getParameter("codigo"));
                Empleado emp2 = dao.listarEmpleado(codigo2);
                request.setAttribute("empleado", emp2);
                request.getRequestDispatcher("EDITEmpleado.jsp").forward(request, response);
                break;
            case "Actualizar":
                int codigo3 = Integer.parseInt(request.getParameter("codigo"));
                String nombre3 = request.getParameter("nombre");
                String direccion3 = request.getParameter("direccion");
                String correo3 = request.getParameter("correo");
                String fechaTxt3 = request.getParameter("fecha");
                System.out.println(fechaTxt3);
                LocalDate localDate3 = LocalDate.parse(fechaTxt3);
                java.sql.Date fecha3 = java.sql.Date.valueOf(localDate3);
                Empleado emp3 = new Empleado(codigo3, nombre3, direccion3, correo3, fecha3);
               
                dao.actualizar(emp3);
                request.getRequestDispatcher("ControladorEmpleados?accion=Listar").forward(request, response);
                break;
            case "Eliminar":
                int codigo4 = Integer.parseInt(request.getParameter("codigo"));
                dao.eliminar(codigo4);
                request.getRequestDispatcher("ControladorEmpleados?accion=Listar").forward(request, response);
                break;
        }

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
