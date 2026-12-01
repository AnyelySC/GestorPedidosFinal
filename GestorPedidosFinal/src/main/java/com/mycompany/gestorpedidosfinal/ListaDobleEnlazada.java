/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.Iterator;

public class ListaDobleEnlazada<T> implements Iterable<T> {
    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;
    private NodoDoble<T> cursor;
    private int tamano;

    public void insertarFinal(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (cabeza == null) {
            cabeza = cola = cursor = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        tamano++;
    }

    public boolean eliminar(T dato) {
        NodoDoble<T> actual = cabeza;
        while (actual != null && !actual.dato.equals(dato)) actual = actual.siguiente;
        if (actual == null) return false;

        if (actual.anterior != null) actual.anterior.siguiente = actual.siguiente;
        else cabeza = actual.siguiente;

        if (actual.siguiente != null) actual.siguiente.anterior = actual.anterior;
        else cola = actual.anterior;

        if (cursor == actual) cursor = cabeza;
        tamano--;
        return true;
    }

    public T cursorActual() { return cursor == null ? null : cursor.dato; }

    public T avanzar() {
        if (cursor != null && cursor.siguiente != null) cursor = cursor.siguiente;
        return cursorActual();
    }

    public T retroceder() {
        if (cursor != null && cursor.anterior != null) cursor = cursor.anterior;
        return cursorActual();
    }

    public boolean estaVacia() { return cabeza == null; }
    public int getTamano() { return tamano; }

    public void vaciar() {
        cabeza = cola = cursor = null;
        tamano = 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            NodoDoble<T> actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public T next() {
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
}
