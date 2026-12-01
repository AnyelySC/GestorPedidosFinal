/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class PilaArreglo<T> {
    private Object[] datos;
    private int tope = -1;

    public PilaArreglo(int capacidad) { datos = new Object[capacidad]; }

    public boolean estaLlena() { return tope == datos.length - 1; }
    public boolean estaVacia() { return tope == -1; }

    public void push(T dato) {
        if (estaLlena()) throw new IllegalStateException("Pila llena");
        datos[++tope] = dato;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (estaVacia()) throw new IllegalStateException("Pila vacía");
        T dato = (T) datos[tope];
        datos[tope--] = null;
        return dato;
    }

    @SuppressWarnings("unchecked")
    public T verTope() { return estaVacia() ? null : (T) datos[tope]; }
}
