/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

public class MatrizOperaciones {
    private double[][] datos;
    private int n;

    public MatrizOperaciones(double[][] valores) {
        this.n = valores.length;
        this.datos = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) datos[i][j] = valores[i][j];
    }

    public boolean esTriangularInferior() {
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++)
                if (datos[i][j] != 0) return false;
        return true;
    }

    public boolean esTriangularSuperior() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < i; j++)
                if (datos[i][j] != 0) return false;
        return true;
    }

    public boolean esTridiagonal() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (Math.abs(i - j) > 1 && datos[i][j] != 0) return false;
        return true;
    }

    public boolean esSimetrica() {
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (datos[i][j] != datos[j][i]) return false;
        return true;
    }

    public MatrizOperaciones transponer() {
        double[][] t = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) t[j][i] = datos[i][j];
        return new MatrizOperaciones(t);
    }

    public double determinante() { return detRec(datos, n); }

    private double detRec(double[][] m, int tam) {
        if (tam == 1) return m[0][0];
        if (tam == 2) return m[0][0] * m[1][1] - m[0][1] * m[1][0];
        double det = 0;
        for (int col = 0; col < tam; col++) {
            det += Math.pow(-1, col) * m[0][col] * detRec(menor(m, tam, col), tam - 1);
        }
        return det;
    }

    private double[][] menor(double[][] m, int tam, int colExcluir) {
        double[][] r = new double[tam - 1][tam - 1];
        for (int i = 1; i < tam; i++) {
            int c = 0;
            for (int j = 0; j < tam; j++) {
                if (j == colExcluir) continue;
                r[i - 1][c++] = m[i][j];
            }
        }
        return r;
    }

    // Inversión por Gauss-Jordan; devuelve null si la matriz es singular
    public MatrizOperaciones invertir() {
        double[][] a = new double[n][2 * n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) a[i][j] = datos[i][j];
            a[i][n + i] = 1;
        }
        for (int col = 0; col < n; col++) {
            int piv = col;
            for (int i = col + 1; i < n; i++) if (Math.abs(a[i][col]) > Math.abs(a[piv][col])) piv = i;
            if (Math.abs(a[piv][col]) < 1e-12) return null;
            double[] tmp = a[col]; a[col] = a[piv]; a[piv] = tmp;
            double p = a[col][col];
            for (int j = 0; j < 2 * n; j++) a[col][j] /= p;
            for (int i = 0; i < n; i++) {
                if (i == col) continue;
                double f = a[i][col];
                for (int j = 0; j < 2 * n; j++) a[i][j] -= f * a[col][j];
            }
        }
        double[][] inv = new double[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) inv[i][j] = a[i][n + j];
        return new MatrizOperaciones(inv);
    }

    public void imprimir() {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) System.out.printf("%9.3f", datos[i][j]);
            System.out.println();
        }
    }
}
