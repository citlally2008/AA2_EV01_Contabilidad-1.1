package app;

import db.ConexionDB;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VentanaRegistro extends JFrame {

    private JTextField txtFecha, txtDebe, txtHaber, txtValor, txtDescripcion;

    public VentanaRegistro() {
        setTitle("Registro de Asiento Contable");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel de formulario
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        txtFecha = new JTextField();
        panel.add(txtFecha);

        panel.add(new JLabel("Cuenta Débito:"));
        txtDebe = new JTextField();
        panel.add(txtDebe);

        panel.add(new JLabel("Cuenta Crédito:"));
        txtHaber = new JTextField();
        panel.add(txtHaber);

        panel.add(new JLabel("Valor:"));
        txtValor = new JTextField();
        panel.add(txtValor);

        panel.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextField();
        panel.add(txtDescripcion);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarTransaccion());
        panel.add(btnGuardar);

        // Espacio vacío
        panel.add(new JLabel());

        add(panel);
    }

    private void guardarTransaccion() {
        String fecha = txtFecha.getText();
        String debe = txtDebe.getText();
        String haber = txtHaber.getText();
        String valor = txtValor.getText();
        String descripcion = txtDescripcion.getText();

        String sql = "INSERT INTO transacciones (fecha, cuenta_debe, cuenta_haber, valor, descripcion) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fecha);
            ps.setString(2, debe);
            ps.setString(3, haber);
            ps.setBigDecimal(4, new java.math.BigDecimal(valor));
            ps.setString(5, descripcion);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ Transacción registrada con éxito.");
            limpiarCampos();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Error al guardar: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtFecha.setText("");
        txtDebe.setText("");
        txtHaber.setText("");
        txtValor.setText("");
        txtDescripcion.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaRegistro().setVisible(true));
    }
}
