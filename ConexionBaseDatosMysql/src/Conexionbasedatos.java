/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author lenin
 */
public class Conexionbasedatos {
    
    final static private String URL = "jdbc:mysql://localhost:3306/Conexionbasedatos";
    final static private String USUARIO = "root";
    final static private String PASSWORD = "";  
    
    Connection conexion = null;
     
     public Connection obtieneConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión exitosa");
        } catch (ClassNotFoundException ex) {
            System.out.println("");
        } catch (SQLException ex) {
            System.out.println("Error al conectar con la base de datos: " + ex.getMessage());
        }
        return conexion;
    }

    public static void main(String[] args) {
        Conexionbasedatos conexionBD = new Conexionbasedatos();
        Connection conex = conexionBD.obtieneConexion();

        if (conex != null) {
            System.out.println("La conexión se realizó correctamente.");
        } else {
            System.out.println("No se pudo conectar.");
        }
    }
}

