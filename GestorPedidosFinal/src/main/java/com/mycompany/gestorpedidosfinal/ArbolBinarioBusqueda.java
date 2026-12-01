/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.ArrayList;
import java.util.List;

public class ArbolBinarioBusqueda<T extends Comparable<T>> {
    protected NodoArbol<T> raiz;
    protected int tamano;

    public boolean estaVacio() { return raiz == null; }
    public int getTamano() { return tamano; }

    public void insertar(T dato) { raiz = insertarRec(raiz, dato); }

    private NodoArbol<T> insertarRec(NodoArbol<T> nodo, T dato) {
        if (nodo == null) {
            tamano++;
            return new NodoArbol<>(dato);
        }
        int cmp = dato.compareTo(nodo.dato);
        if (cmp < 0) nodo.izquierdo = insertarRec(nodo.izquierdo, dato);
        else if (cmp > 0) nodo.derecho = insertarRec(nodo.derecho, dato);
        return nodo;
    }

    public T buscar(T clave) {
        NodoArbol<T> actual = raiz;
        while (actual != null) {
            int cmp = clave.compareTo(actual.dato);
            if (cmp == 0) return actual.dato;
            actual = cmp < 0 ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public boolean eliminar(T clave) {
        int antes = tamano;
        raiz = eliminarRec(raiz, clave);
        return tamano < antes;
    }

    private NodoArbol<T> eliminarRec(NodoArbol<T> nodo, T clave) {
        if (nodo == null) return null;
        int cmp = clave.compareTo(nodo.dato);
        if (cmp < 0) {
            nodo.izquierdo = eliminarRec(nodo.izquierdo, clave);
        } else if (cmp > 0) {
            nodo.derecho = eliminarRec(nodo.derecho, clave);
        } else {
            if (nodo.izquierdo == null) { tamano--; return nodo.derecho; }
            if (nodo.derecho == null) { tamano--; return nodo.izquierdo; }
            NodoArbol<T> sucesor = nodo.derecho;
            while (sucesor.izquierdo != null) sucesor = sucesor.izquierdo;
            nodo.dato = sucesor.dato;
            nodo.derecho = eliminarRec(nodo.derecho, sucesor.dato);
        }
        return nodo;
    }

    public List<T> enOrden() {
        List<T> l = new ArrayList<>();
        enOrdenRec(raiz, l);
        return l;
    }

    private void enOrdenRec(NodoArbol<T> n, List<T> l) {
        if (n == null) return;
        enOrdenRec(n.izquierdo, l);
        l.add(n.dato);
        enOrdenRec(n.derecho, l);
    }

    public List<T> preOrden() {
        List<T> l = new ArrayList<>();
        preOrdenRec(raiz, l);
        return l;
    }

    private void preOrdenRec(NodoArbol<T> n, List<T> l) {
        if (n == null) return;
        l.add(n.dato);
        preOrdenRec(n.izquierdo, l);
        preOrdenRec(n.derecho, l);
    }

    public List<T> postOrden() {
        List<T> l = new ArrayList<>();
        postOrdenRec(raiz, l);
        return l;
    }

    private void postOrdenRec(NodoArbol<T> n, List<T> l) {
        if (n == null) return;
        postOrdenRec(n.izquierdo, l);
        postOrdenRec(n.derecho, l);
        l.add(n.dato);
    }

    public int altura() { return alturaRec(raiz); }

    private int alturaRec(NodoArbol<T> n) {
        return n == null ? 0 : 1 + Math.max(alturaRec(n.izquierdo), alturaRec(n.derecho));
    }
}
