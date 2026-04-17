package org.example;

import java.sql.*;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";

        String letraABuscar = "a";

        String sql = "SELECT ID, NOMBRE, SALARIO " +
                "FROM EMPLEADO " +
                "WHERE UPPER(NOMBRE) " +
                "LIKE UPPER(?)";

        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + letraABuscar + "%");

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("Empleados cuyo nombre contiene la letra: " + letraABuscar );

                while (rs.next()) {
                    int id = rs.getInt("ID");
                    String nombre = rs.getString("NOMBRE");
                    double salario = rs.getDouble("SALARIO");

                    System.out.println("ID: " + id + "  Nombre: " + nombre + "  Salario: " + salario);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al leer base de datos: " + e.getMessage());
        }
    }
}
