/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class ColaArreglo<T> {
    private Object[] datos;
    private int frente = 0;
    private int ultimo = -1;
    private int tamano = 0;

    public ColaArreglo(int capacidad) { datos = new Object[capacidad]; }

    public boolean estaLlena() { return tamano == datos.length; }
    public boolean estaVacia() { return tamano == 0; }

    public void enqueue(T dato) {
        if (estaLlena()) throw new IllegalStateException("Cola llena");
        ultimo = (ultimo + 1) % datos.length;
        datos[ultimo] = dato;
        tamano++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (estaVacia()) throw new IllegalStateException("Cola vacía");
        T dato = (T) datos[frente];
        datos[frente] = null;
        frente = (frente + 1) % datos.length;
        tamano--;
        return dato;
    }
}
