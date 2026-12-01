/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class Pedido implements Comparable<Pedido> {

    public enum Estado { PENDIENTE, EN_PROCESO, ENTREGADO, CANCELADO }
    public enum Prioridad { NORMAL, URGENTE }

    private int id;
    private Cliente cliente;
    private ListaEnlazadasSimple<DetallePedido> detalles = new ListaEnlazadasSimple<>();
    private Estado estado = Estado.PENDIENTE;
    private Prioridad prioridad;
    private int sucursalOrigen;

    public Pedido(int id, Cliente cliente, int sucursalOrigen, Prioridad prioridad) {
        this.id = id;
        this.cliente = cliente;
        this.sucursalOrigen = sucursalOrigen;
        this.prioridad = prioridad;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
    public Prioridad getPrioridad() { return prioridad; }
    public int getSucursalOrigen() { return sucursalOrigen; }
    public ListaEnlazadasSimple<DetallePedido> getDetalles() { return detalles; }

    public void agregarDetalle(DetallePedido d) { detalles.insertarFinal(d); }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido d : detalles) total += d.getSubtotal();
        return total;
    }

    @Override
    public int compareTo(Pedido o) { return Integer.compare(this.id, o.id); }

    @Override
    public boolean equals(Object o) { return o instanceof Pedido && ((Pedido) o).id == id; }

    @Override
    public int hashCode() { return Integer.hashCode(id); }

    @Override
    public String toString() {
        String nombreCliente = cliente != null ? cliente.getNombre() : "N/A";
        return String.format("Pedido #%d | Cliente: %s | Estado: %s | Prioridad: %s | Total: S/ %.2f",
                id, nombreCliente, estado, prioridad, calcularTotal());
    }
}
