/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class NodoArbol<T> {
    T dato;
    NodoArbol<T> izquierdo;
    NodoArbol<T> derecho;

    public NodoArbol(T dato) { this.dato = dato; }
}
