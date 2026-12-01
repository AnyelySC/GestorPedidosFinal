/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.Objects;

public class Producto implements Comparable<Producto> {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;

    public Producto(String codigo, String nombre, double precio, int stock, String categoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    public String getCodigo() { 
        return codigo; 
    }
    public String getNombre() { 
        return nombre; 
    }
    public double getPrecio() { 
        return precio; 
    }
    public int getStock() { 
        return stock; 
    }
    public String getCategoria() { 
        return categoria; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public void setPrecio(double precio) { 
        this.precio = precio; 
    }
    public void setStock(int stock) { 
        this.stock = stock; 
    }
    public void setCategoria(String categoria) { 
        this.categoria = categoria; 
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor a cero."
            );
        }
        if (cantidad > stock) {
            throw new IllegalArgumentException(
                "Stock insuficiente para " + nombre
            );
        }
        stock -= cantidad;
    }

    public Producto clonar() {
        return new Producto(codigo, nombre, precio, stock, categoria);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Producto)) return false;
        return codigo.equals(((Producto) o).codigo);
    }

    @Override
    public int hashCode() { 
        return Objects.hash(codigo); 
    }

    @Override
    public int compareTo(Producto o) { 
        return this.codigo.compareTo(o.codigo); 
    }

    @Override
    public String toString() {
        return String.format("[%s] %-20s S/ %8.2f  Stock:%-4d Cat:%s", codigo, nombre, precio, stock, categoria);
    }
}

