/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Gabriel
 */
public class EmpleadoDAO {
    
    private Connection getConexion() {
        ConexionBDD conexion = new ConexionBDD();
        return conexion.conectar();
    }
    
    public void eliminar(int codigo){
        String consulta = "DELETE from EMPLEADOS where CODIGO_EMPLEADO = ?";
        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(consulta);
            ps.setInt(1, codigo);
            int r =ps.executeUpdate();
            System.out.println(r);
        } catch (SQLException e) {
            System.out.println("Error en eliminar EMpleado: " + e.toString());
        }
    }
    
    public void actualizar(Empleado emp){
         String consulta = "UPDATE EMPLEADOS SET "
                + "NOMBRE=?, DIRECCION=?, CORREO_ELECTRONICO=?, "
                + "FECHA_ALTA=? WHERE CODIGO_EMPLEADO=?";
        try{
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(consulta);
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getDireccion());
            ps.setString(3, emp.getCorreo());
            ps.setDate(4, emp.getFecha());
            ps.setInt(5, emp.getCodigo());
            ps.executeUpdate();

        }catch(SQLException e){
            System.out.println("Error en actualizarEMpleado" + e.toString());
        }
    }
    
    public Empleado listarEmpleado(int codigo){
        String consulta = "select * from EMPLEADOS where CODIGO_EMPLEADO = ?";
        Empleado e = new Empleado();
        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(consulta);
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                e.setCodigo(Integer.parseInt(rs.getString("CODIGO_EMPLEADO")));
                e.setNombre(rs.getString("NOMBRE"));
                e.setDireccion(rs.getString("DIRECCION"));
                e.setCorreo(rs.getString("CORREO_ELECTRONICO"));
                e.setFecha(rs.getDate("FECHA_ALTA"));
            }
        } catch (SQLException e1) {
            System.out.println("Error en ListarEmpleado: " + e1.toString());
        }
        return e;
    }
    
    public void agregarEmpleado(Empleado emp){
        String consulta = "INSERT INTO EMPLEADOS "
                + "(CODIGO_EMPLEADO, NOMBRE, DIRECCION, CORREO_ELECTRONICO, FECHA_ALTA) VALUES (?,?,?,?,?)";
        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(consulta);
            ps.setInt(1, emp.getCodigo());
            ps.setString(2, emp.getNombre());
            ps.setString(3, emp.getDireccion());
            ps.setString(4, emp.getCorreo());
            ps.setDate(5, emp.getFecha());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error al añadir un empleado: " + e.toString());
        }
    }
    
    public ArrayList<Empleado> listar() {
        ArrayList<Empleado> lista = new ArrayList<>();
        String consulta = "SELECT * FROM EMPLEADOS";

        try {
            Connection con = getConexion();
            PreparedStatement ps = con.prepareStatement(consulta);
            ResultSet rs = ps.executeQuery();
                  
            while (rs.next()) {
                int codigo = rs.getInt("CODIGO_EMPLEADO");
                System.out.println(codigo);
                String nombre = rs.getString("NOMBRE");
                String direccion = rs.getString("DIRECCION");
                String correo = rs.getString("CORREO_ELECTRONICO");
                Date fecha = rs.getDate("FECHA_ALTA");

                Empleado emp = new Empleado(codigo, nombre, direccion, correo, fecha);

                lista.add(emp);
            }
        } catch (SQLException e) {
            System.out.println("Error en listar() DAO" + e.toString());
        }
        return lista;
    }
}
