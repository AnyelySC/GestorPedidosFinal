/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class NodoDoble<T> {
    T dato;
    NodoDoble<T> anterior;
    NodoDoble<T> siguiente;

    public NodoDoble(T dato) { this.dato = dato; }
}
