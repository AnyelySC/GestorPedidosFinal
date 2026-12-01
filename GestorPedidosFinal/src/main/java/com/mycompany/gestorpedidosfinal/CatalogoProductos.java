/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.Arrays;

public class CatalogoProductos {
    private Producto[] productos;
    private int cantidad;

    public CatalogoProductos(int capacidad) {
        productos = new Producto[capacidad];
    }

    public boolean insertar(Producto p) {
        if (p == null) return false;
        if (cantidad >= productos.length) return false;
        if (p.getCodigo() == null || p.getCodigo().trim().isEmpty())
            return false;
        if (p.getPrecio() <= 0 || p.getStock() < 0)
            return false;
        if (buscarPorCodigo(p.getCodigo()) != null)
            return false;
        productos[cantidad++] = p;
        return true;
    }

    public boolean actualizar(String codigo, double nuevoPrecio, int nuevoStock) {
        if (codigo == null || codigo.trim().isEmpty())
            return false;
        if (nuevoPrecio <= 0 || nuevoStock < 0)
            return false;
        Producto p = buscarPorCodigo(codigo);
        if (p == null) return false;
        p.setPrecio(nuevoPrecio);
        p.setStock(nuevoStock);
        return true;
    }

    public boolean eliminar(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (productos[i].getCodigo().equals(codigo)) {
                for (int j = i; j < cantidad - 1; j++) productos[j] = productos[j + 1];
                productos[--cantidad] = null;
                return true;
            }
        }
        return false;
    }

    public Producto buscarPorCodigo(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (productos[i].getCodigo().equals(codigo)) return productos[i];
        }
        return null;
    }

    public void recorrer() {
        for (int i = 0; i < cantidad; i++) System.out.println(productos[i]);
    }

    public Producto[] copiar() {
        Producto[] copia = new Producto[cantidad];
        for (int i = 0; i < cantidad; i++) copia[i] = productos[i].clonar();
        return copia;
    }

    public boolean comparar(CatalogoProductos otro) {
        if (this.cantidad != otro.cantidad) return false;
        for (int i = 0; i < cantidad; i++) {
            if (!this.productos[i].equals(otro.productos[i])) return false;
        }
        return true;
    }

    public static Producto[] fusionar(Producto[] a, Producto[] b) {
        Producto[] resultado = new Producto[a.length + b.length];
        System.arraycopy(a, 0, resultado, 0, a.length);
        System.arraycopy(b, 0, resultado, a.length, b.length);
        return resultado;
    }

    public Producto[] getProductos() { return Arrays.copyOf(productos, cantidad); }
    public int getCantidad() { return cantidad; }
}
