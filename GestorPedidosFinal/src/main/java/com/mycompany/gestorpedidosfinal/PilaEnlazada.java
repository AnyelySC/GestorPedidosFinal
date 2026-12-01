/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class PilaEnlazada<T> {
    private NodoSimple<T> tope;
    private int tamano;

    public boolean estaVacia() { return tope == null; }
    public int getTamano() { return tamano; }

    public void push(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamano++;
    }

    public T pop() {
        if (estaVacia()) throw new IllegalStateException("Pila vacía");
        T dato = tope.dato;
        tope = tope.siguiente;
        tamano--;
        return dato;
    }

    public T verTope() { return estaVacia() ? null : tope.dato; }
}

