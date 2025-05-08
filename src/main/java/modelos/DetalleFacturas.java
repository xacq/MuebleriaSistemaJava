/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

public class DetalleFacturas {
    private int id;
    private int cantidad;
    private double precioUnitario;
    private double subtotalProducto;
    private double valorIvaProducto;
    private double totalProducto;
    private int productoId;
    private int facturaId;

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getSubtotalProducto() {
        return subtotalProducto;
    }

    public void setSubtotalProducto(double subtotalProducto) {
        this.subtotalProducto = subtotalProducto;
    }

    public double getValorIvaProducto() {
        return valorIvaProducto;
    }

    public void setValorIvaProducto(double valorIvaProducto) {
        this.valorIvaProducto = valorIvaProducto;
    }

    public double getTotalProducto() {
        return totalProducto;
    }

    public void setTotalProducto(double totalProducto) {
        this.totalProducto = totalProducto;
    }

    public int getProductoId() {
        return productoId;
    }

    public void setProductoId(int productoId) {
        this.productoId = productoId;
    }

    public int getFacturaId() {
        return facturaId;
    }

    public void setFacturaId(int facturaId) {
        this.facturaId = facturaId;
    }
    
}