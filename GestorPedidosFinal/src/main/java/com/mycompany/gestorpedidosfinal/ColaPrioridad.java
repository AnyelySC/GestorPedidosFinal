/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.Comparator;

public class ColaPrioridad<T> {
    private NodoSimple<T> frente;
    private int tamano;
    private Comparator<T> comparador;

    public ColaPrioridad(Comparator<T> comparador) { this.comparador = comparador; }

    public boolean estaVacia() { return frente == null; }
    public int getTamano() { return tamano; }

    // Inserta manteniendo el orden de prioridad (menor valor = se atiende antes)
    public void insertar(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        if (frente == null || comparador.compare(dato, frente.dato) < 0) {
            nuevo.siguiente = frente;
            frente = nuevo;
        } else {
            NodoSimple<T> actual = frente;
            while (actual.siguiente != null && comparador.compare(actual.siguiente.dato, dato) <= 0) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamano++;
    }

    public T atender() {
        if (estaVacia()) throw new IllegalStateException("Cola de prioridad vacía");
        T dato = frente.dato;
        frente = frente.siguiente;
        tamano--;
        return dato;
    }

    public T verSiguiente() { return estaVacia() ? null : frente.dato; }
}
