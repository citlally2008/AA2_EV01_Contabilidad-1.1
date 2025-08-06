package dao;

import db.ConexionDB;
import model.Asiento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsientoDAO {

    // Crear (INSERT)
    public boolean insertarAsiento(Asiento asiento) {
        String sql = "INSERT INTO asientos (fecha, cuenta_debe, cuenta_haber, valor, descripcion) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            java.sql.Date fechaSQL = new java.sql.Date(asiento.getFecha().getTime());

            stmt.setDate(1, fechaSQL);
            stmt.setString(2, asiento.getCuentaDebe());
            stmt.setString(3, asiento.getCuentaHaber());
            stmt.setDouble(4, asiento.getValor());
            stmt.setString(5, asiento.getDescripcion());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar asiento.");
            e.printStackTrace();
            return false;
        }
    }

    // Leer (SELECT todos)
    public List<Asiento> obtenerTodos() {
        List<Asiento> lista = new ArrayList<>();
        String sql = "SELECT * FROM asientos";

        try (Connection conn = ConexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Asiento a = new Asiento();
                a.setId(rs.getInt("id"));
                a.setFecha(rs.getDate("fecha"));
                a.setCuentaDebe(rs.getString("cuenta_debe"));
                a.setCuentaHaber(rs.getString("cuenta_haber"));
                a.setValor(rs.getDouble("valor"));
                a.setDescripcion(rs.getString("descripcion"));
                lista.add(a);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al obtener asientos.");
            e.printStackTrace();
        }

        return lista;
    }

    // (Puedes añadir luego Actualizar y Eliminar si quieres, pero con estos dos ya puedes insertar y consultar)

}
