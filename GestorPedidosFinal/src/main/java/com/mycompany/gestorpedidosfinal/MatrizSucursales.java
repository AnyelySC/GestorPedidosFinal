/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class MatrizSucursales {
    private double[][] distancias; 
    private String[] nombres;
    private int n;

    public MatrizSucursales(String[] nombres) {
        this.nombres = nombres;
        this.n = nombres.length;
        this.distancias = new double[n][n];
    }

    public void definirDistancia(int i, int j, double km) {
        if (i < 0 || i >= n || j < 0 || j >= n) {
            throw new IllegalArgumentException("Sucursal no valida.");
        }
        if (km < 0) {
            throw new IllegalArgumentException(
                "La distancia no puede ser negativa."
            );
        }
        distancias[i][j] = km;
        distancias[j][i] = km;
    }

    public double getDistancia(int i, int j) { return distancias[i][j]; }

    public boolean esSimetrica() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (distancias[i][j] != distancias[j][i]) return false;
        return true;
    }

    public double calcularCostoEnvio(
        int origen,
        int destino,
        double costoPorKm) {

        if (origen < 0 || origen >= n ||
            destino < 0 || destino >= n) {
            throw new IllegalArgumentException("Sucursal no valida.");
        }

        if (costoPorKm < 0) {
            throw new IllegalArgumentException(
                "El costo por kilometro no puede ser negativo."
            );
        }

        return distancias[origen][destino] * costoPorKm;
    }

    public void imprimir() {
        System.out.printf("%-14s", "");
        for (String nom : nombres) System.out.printf("%-14s", nom);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%-14s", nombres[i]);
            for (int j = 0; j < n; j++) System.out.printf("%-14.1f", distancias[i][j]);
            System.out.println();
        }
    }

    public String[] getNombres() { return nombres; }
}
