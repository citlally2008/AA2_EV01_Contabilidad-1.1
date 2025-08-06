package model;

import java.util.Date;

public class Asiento {
    private int id;
    private Date fecha;
    private String cuentaDebe;
    private String cuentaHaber;
    private double valor;
    private String descripcion;

    // Constructor vacío
    public Asiento() {}

    // Constructor con todos los campos
    public Asiento(int id, Date fecha, String cuentaDebe, String cuentaHaber, double valor, String descripcion) {
        this.id = id;
        this.fecha = fecha;
        this.cuentaDebe = cuentaDebe;
        this.cuentaHaber = cuentaHaber;
        this.valor = valor;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public String getCuentaDebe() { return cuentaDebe; }
    public void setCuentaDebe(String cuentaDebe) { this.cuentaDebe = cuentaDebe; }

    public String getCuentaHaber() { return cuentaHaber; }
    public void setCuentaHaber(String cuentaHaber) { this.cuentaHaber = cuentaHaber; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
