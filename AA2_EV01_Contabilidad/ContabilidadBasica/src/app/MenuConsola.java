package app;

import db.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class MenuConsola {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n========= MENÚ PRINCIPAL =========");
            System.out.println("1. Registrar transacción contable");
            System.out.println("2. Ver movimientos por cuenta");
            System.out.println("3. Ver balance de prueba");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> registrarTransaccion(scanner);
                case 2 -> verMovimientos(scanner);
                case 3 -> verBalance();
                case 4 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 4);
    }

    public static void registrarTransaccion(Scanner scanner) {
        System.out.println("\n--- Registrar transacción ---");
        System.out.print("Fecha (YYYY-MM-DD): ");
        String fecha = scanner.nextLine();
        System.out.print("Cuenta Débito (11105): ");
        String cuentaDebe = scanner.nextLine();
        System.out.print("Cuenta Crédito (ej: 4105): ");
        String cuentaHaber = scanner.nextLine();
        System.out.print("Valor: ");
        double valor = scanner.nextDouble();
        scanner.nextLine(); // limpiar buffer
        System.out.print("Descripción (opcional): ");
        String descripcion = scanner.nextLine();

        String sql = "INSERT INTO transacciones (fecha, cuenta_debe, cuenta_haber, valor, descripcion) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, fecha);
            stmt.setString(2, cuentaDebe);
            stmt.setString(3, cuentaHaber);
            stmt.setDouble(4, valor);
            stmt.setString(5, descripcion);
            stmt.executeUpdate();
            System.out.println("✅ Transacción registrada exitosamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al registrar la transacción.");
            e.printStackTrace();
        }
    }

    public static void verMovimientos(Scanner scanner) {
        System.out.println("\n--- Ver movimientos por cuenta ---");
        System.out.print("Ingrese el número de cuenta: ");
        String cuenta = scanner.nextLine();

        String sql = "SELECT * FROM transacciones WHERE cuenta_debe = ? OR cuenta_haber = ? ORDER BY fecha";

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cuenta);
            stmt.setString(2, cuenta);
            ResultSet rs = stmt.executeQuery();

            System.out.printf("%-10s %-12s %-12s %-10s %-30s\n", "Fecha", "Cuenta Debe", "Cuenta Haber", "Valor", "Descripción");
            System.out.println("-------------------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-10s %-12s %-12s %-10.2f %-30s\n",
                        rs.getString("fecha"),
                        rs.getString("cuenta_debe"),
                        rs.getString("cuenta_haber"),
                        rs.getDouble("valor"),
                        rs.getString("descripcion"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al consultar movimientos.");
            e.printStackTrace();
        }
    }

    public static void verBalance() {
        System.out.println("\n--- Balance de prueba ---");

        String sql = """
                SELECT cuenta, 
                    SUM(CASE WHEN cuenta = cuenta_debe THEN valor ELSE 0 END) AS total_debe,
                    SUM(CASE WHEN cuenta = cuenta_haber THEN valor ELSE 0 END) AS total_haber
                FROM (
                    SELECT cuenta_debe AS cuenta, valor FROM transacciones
                    UNION ALL
                    SELECT cuenta_haber AS cuenta, valor FROM transacciones
                ) AS movimientos
                GROUP BY cuenta
                ORDER BY cuenta
                """;

        try (Connection conn = ConexionDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.printf("%-10s %-15s %-15s\n", "Cuenta", "Total Débitos", "Total Créditos");
            System.out.println("------------------------------------------------------");

            double sumaDebe = 0;
            double sumaHaber = 0;

            while (rs.next()) {
                String cuenta = rs.getString("cuenta");
                double debe = rs.getDouble("total_debe");
                double haber = rs.getDouble("total_haber");

                sumaDebe += debe;
                sumaHaber += haber;

                System.out.printf("%-10s %-15.2f %-15.2f\n", cuenta, debe, haber);
            }

            System.out.println("------------------------------------------------------");
            System.out.printf("TOTAL     %-15.2f %-15.2f\n", sumaDebe, sumaHaber);

            if (sumaDebe == sumaHaber) {
                System.out.println("✅ El balance está cuadrado.");
            } else {
                System.out.println("⚠️ El balance NO cuadra.");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al calcular el balance.");
            e.printStackTrace();
        }
    }
}