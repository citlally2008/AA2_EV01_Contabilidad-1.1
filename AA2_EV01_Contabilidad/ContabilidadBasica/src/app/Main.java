package app;

import dao.AsientoDAO;
import model.Asiento;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        // Crear un nuevo asiento contable
        Asiento asiento = new Asiento();
        asiento.setFecha(new Date()); // Fecha actual
        asiento.setCuentaDebe("1105"); // Caja
        asiento.setCuentaHaber("4105"); // Ventas
        asiento.setValor(150000.00); // Valor del asiento
        asiento.setDescripcion("Venta de producto");

        // Insertarlo en la base de datos
        AsientoDAO dao = new AsientoDAO();
        boolean exito = dao.insertarAsiento(asiento);

        if (exito) {
            System.out.println("✅ Asiento contable registrado con éxito.");
        } else {
            System.out.println("❌ Error al registrar el asiento.");
        }
    }
}