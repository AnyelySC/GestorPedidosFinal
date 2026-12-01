/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaEnlazadasSimple<T> implements Iterable<T> {
    private NodoSimple<T> cabeza;
    private int tamano;

    public boolean estaVacia() { return cabeza == null; }
    public int getTamano() { return tamano; }

    public void insertarInicio(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamano++;
    }

    public void insertarFinal(T dato) {
        NodoSimple<T> nuevo = new NodoSimple<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoSimple<T> actual = cabeza;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamano++;
    }

    public boolean eliminar(T dato) {
        if (cabeza == null) return false;
        if (cabeza.dato.equals(dato)) {
            cabeza = cabeza.siguiente;
            tamano--;
            return true;
        }
        NodoSimple<T> actual = cabeza;
        while (actual.siguiente != null && !actual.siguiente.dato.equals(dato)) actual = actual.siguiente;
        if (actual.siguiente == null) return false;
        actual.siguiente = actual.siguiente.siguiente;
        tamano--;
        return true;
    }

    public boolean buscar(T dato) {
        for (T t : this) if (t.equals(dato)) return true;
        return false;
    }

    // Ordenamiento por burbuja sobre los nodos
    public void ordenar(Comparator<T> comparador) {
        if (tamano < 2) return;
        boolean intercambio;
        do {
            intercambio = false;
            NodoSimple<T> actual = cabeza;
            while (actual != null && actual.siguiente != null) {
                if (comparador.compare(actual.dato, actual.siguiente.dato) > 0) {
                    T temp = actual.dato;
                    actual.dato = actual.siguiente.dato;
                    actual.siguiente.dato = temp;
                    intercambio = true;
                }
                actual = actual.siguiente;
            }
        } while (intercambio);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private NodoSimple<T> actual = cabeza;
            public boolean hasNext() { return actual != null; }
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }
}
