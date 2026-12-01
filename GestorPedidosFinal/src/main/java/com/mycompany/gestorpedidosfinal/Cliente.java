/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class Cliente {
    private String dni;
    private String nombre;
    private String direccion;
    private ListaEnlazadasSimple<Pedido> historialPedidos = new ListaEnlazadasSimple<>();

    public Cliente(String dni, String nombre, String direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public ListaEnlazadasSimple<Pedido> getHistorialPedidos() { return historialPedidos; }

    @Override
    public String toString() { return nombre + " (DNI: " + dni + ")"; }
}
