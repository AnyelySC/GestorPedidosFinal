/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class ListaCircular<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> actual;
    private int tamano;

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (actual == null) {
            actual = nuevo;
            actual.siguiente = actual;
        } else {
            Nodo<T> temp = actual;
            while (temp.siguiente != actual) temp = temp.siguiente;
            temp.siguiente = nuevo;
            nuevo.siguiente = actual;
        }
        tamano++;
    }

    // Devuelve el turno actual y avanza de forma circular
    public T siguienteTurno() {
        if (actual == null) return null;
        T dato = actual.dato;
        actual = actual.siguiente;
        return dato;
    }

    public boolean estaVacia() { return actual == null; }
    public int getTamano() { return tamano; }
}
