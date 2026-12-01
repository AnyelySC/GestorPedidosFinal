/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class ColaEnlazada<T> {
    private NodoSimple<T> frente;
    private NodoSimple<T> ultimo;
    private int tamano;

    public boolean estaVacia() { return frente == null; }
    public int getTamano() { return tamano; }

    public void enqueue(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        if (ultimo == null) {
            frente = ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        tamano++;
    }

    public T dequeue() {
        if (estaVacia()) throw new IllegalStateException("Cola vacía");
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) ultimo = null;
        tamano--;
        return dato;
    }

    public T verFrente() { return estaVacia() ? null : frente.dato; }
}
