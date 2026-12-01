/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.ArrayList;
import java.util.List;

public class ArbolAVL<T extends Comparable<T>> {

    private class NodoAVL {
        T dato;
        NodoAVL izquierdo, derecho;
        int altura = 1;
        NodoAVL(T dato) { this.dato = dato; }
    }

    private NodoAVL raiz;
    private int rotaciones = 0;

    private int altura(NodoAVL n) { return n == null ? 0 : n.altura; }
    private int factorBalance(NodoAVL n) { return n == null ? 0 : altura(n.izquierdo) - altura(n.derecho); }
    private void actualizarAltura(NodoAVL n) { n.altura = 1 + Math.max(altura(n.izquierdo), altura(n.derecho)); }

    public int getAltura() { return altura(raiz); }
    public int getRotaciones() { return rotaciones; }

    private NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izquierdo;
        y.izquierdo = x.derecho;
        x.derecho = y;
        actualizarAltura(y);
        actualizarAltura(x);
        rotaciones++;
        return x;
    }

    private NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.derecho;
        x.derecho = y.izquierdo;
        y.izquierdo = x;
        actualizarAltura(x);
        actualizarAltura(y);
        rotaciones++;
        return y;
    }

    private NodoAVL balancear(NodoAVL nodo) {
        actualizarAltura(nodo);
        int balance = factorBalance(nodo);
        if (balance > 1) {
            if (factorBalance(nodo.izquierdo) < 0) nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }
        if (balance < -1) {
            if (factorBalance(nodo.derecho) > 0) nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }
        return nodo;
    }

    public void insertar(T dato) { raiz = insertarRec(raiz, dato); }

    private NodoAVL insertarRec(NodoAVL nodo, T dato) {
        if (nodo == null) return new NodoAVL(dato);
        int cmp = dato.compareTo(nodo.dato);
        if (cmp < 0) nodo.izquierdo = insertarRec(nodo.izquierdo, dato);
        else if (cmp > 0) nodo.derecho = insertarRec(nodo.derecho, dato);
        else return nodo;
        return balancear(nodo);
    }

    public T buscar(T clave) {
        NodoAVL actual = raiz;
        while (actual != null) {
            int cmp = clave.compareTo(actual.dato);
            if (cmp == 0) return actual.dato;
            actual = cmp < 0 ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    public void eliminar(T clave) { raiz = eliminarRec(raiz, clave); }

    private NodoAVL eliminarRec(NodoAVL nodo, T clave) {
        if (nodo == null) return null;
        int cmp = clave.compareTo(nodo.dato);
        if (cmp < 0) nodo.izquierdo = eliminarRec(nodo.izquierdo, clave);
        else if (cmp > 0) nodo.derecho = eliminarRec(nodo.derecho, clave);
        else {
            if (nodo.izquierdo == null) return nodo.derecho;
            if (nodo.derecho == null) return nodo.izquierdo;
            NodoAVL sucesor = nodo.derecho;
            while (sucesor.izquierdo != null) sucesor = sucesor.izquierdo;
            nodo.dato = sucesor.dato;
            nodo.derecho = eliminarRec(nodo.derecho, sucesor.dato);
        }
        return balancear(nodo);
    }

    public List<T> enOrden() {
        List<T> l = new ArrayList<>();
        enOrdenRec(raiz, l);
        return l;
    }

    private void enOrdenRec(NodoAVL n, List<T> l) {
        if (n == null) return;
        enOrdenRec(n.izquierdo, l);
        l.add(n.dato);
        enOrdenRec(n.derecho, l);
    }
}
