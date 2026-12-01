/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gestorpedidosfinal;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static GestorPedidos gestor;
    static Cliente cliente = new Cliente("75207452", "Anyely Surco", "Av. Progreso 130");

    public static void main(String[] args) {
        gestor = new GestorPedidos(50, new String[]{"Hunter", "Miraflores", "Yanahuara"});
        cargarDatosIniciales();

        int op;
        do {
            System.out.println("\n===== GESTOR DE PEDIDOS =====");
            System.out.println("1. Catalogo de productos (arreglos)");
            System.out.println("2. Carrito y pedidos (listas, pilas, colas)");
            System.out.println("3. Consultas (arboles BST y AVL)");
            System.out.println("4. Sucursales y repartidores (matriz y lista circular)");
            System.out.println("5. Demostraciones del silabo");
            System.out.println("6. Reportes y estadisticas");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            op = leerEntero();
            switch (op) {
                case 1: menuCatalogo(); break;
                case 2: menuPedidos(); break;
                case 3: menuConsultas(); break;
                case 4: menuSucursales(); break;
                case 5: menuDemos(); break;
                case 6: menuReportes(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opcion invalida.");
            }
        } while (op != 0);
    }

    static void cargarDatosIniciales() {
        gestor.registrarProducto(new Producto("P003", "Teclado mecanico", 180.00, 30, "Tecnologia"));
        gestor.registrarProducto(new Producto("P001", "Laptop Lenovo", 2500.00, 10, "Tecnologia"));
        gestor.registrarProducto(new Producto("P004", "Monitor 24 pulg", 650.00, 15, "Tecnologia"));
        gestor.registrarProducto(new Producto("P002", "Mouse inalambrico", 45.00, 50, "Tecnologia"));
        gestor.getSucursales().definirDistancia(0, 1, 8.5);
        gestor.getSucursales().definirDistancia(0, 2, 6.2);
        gestor.getSucursales().definirDistancia(1, 2, 4.0);
        gestor.registrarRepartidor("Carlos");
        gestor.registrarRepartidor("Ana");
        gestor.registrarRepartidor("Luis");
    }

    static void menuCatalogo() {
        System.out.println("\n-- Catalogo --");
        System.out.println("1. Ver");
        System.out.println("2. Registrar");
        System.out.println("3. Actualizar");
        System.out.println("4. Eliminar");
        System.out.println("5. Buscar");
        System.out.println("6. Copiar catalogo");
        System.out.print("Opcion: ");
        int op = leerEntero();
        switch (op) {
            case 1: gestor.getCatalogo().recorrer(); break;
            case 2:
                System.out.print("Codigo: "); String cod = sc.nextLine();
                System.out.print("Nombre: "); String nom = sc.nextLine();
                System.out.print("Precio: "); double pr = leerDouble();
                System.out.print("Stock: "); int st = leerEntero();
                System.out.print("Categoria: "); String cat = sc.nextLine();
                System.out.println(gestor.registrarProducto(new Producto(cod, nom, pr, st, cat))
                        ? "Producto registrado." : "Catalogo lleno.");
                break;
            case 3:
                System.out.print("Codigo: "); String c3 = sc.nextLine();
                System.out.print("Nuevo precio: "); double p3 = leerDouble();
                System.out.print("Nuevo stock: "); int s3 = leerEntero();
                System.out.println(gestor.getCatalogo().actualizar(c3, p3, s3) ? "Actualizado." : "No encontrado.");
                break;
            case 4:
                System.out.print("Codigo: ");
                System.out.println(gestor.eliminarProducto(sc.nextLine()) ? "Eliminado." : "No encontrado.");
                break;
            case 5:
                System.out.print("Codigo: ");
                Producto p = gestor.buscarProducto(sc.nextLine());
                System.out.println(p != null ? p : "No encontrado.");
                break;
            case 6:
                for (Producto x : gestor.getCatalogo().copiar()) System.out.println(" - " + x);
                break;
            default: System.out.println("Opcion invalida.");
        }
    }

    static void menuPedidos() {
        System.out.println("\n-- Carrito y pedidos --");
        System.out.println("1. Agregar al carrito");
        System.out.println("2. Deshacer ultima accion");
        System.out.println("3. Ver carrito");
        System.out.println("4. Navegar carrito (anterior/siguiente)");
        System.out.println("5. Confirmar pedido");
        System.out.println("6. Procesar siguiente pedido");
        System.out.println("7. Historial del cliente (ordenado por total)");
        System.out.print("Opcion: ");
        int op = leerEntero();
        switch (op) {
            case 1: {
                System.out.print("Codigo: ");
                Producto p = gestor.buscarProducto(sc.nextLine());
                if (p == null) { System.out.println("No encontrado."); break; }
                System.out.print("Cantidad: ");
                int c = leerEntero();
                if (c <= 0) { System.out.println("Cantidad invalida."); break; }
                try {
                    gestor.agregarAlCarrito(p, c);
                    System.out.println("Producto agregado correctamente.");

                } catch (IllegalArgumentException e) {
                    System.out.println("ERROR: " + e.getMessage());
                }
                break;
            }
            case 2: {
                DetallePedido d = gestor.deshacerUltimaAccion();
                System.out.println(d != null ? "Se deshizo: " + d : "Nada que deshacer.");
                break;
            }
            case 3:
                if (gestor.getCarrito().estaVacia()) System.out.println("Carrito vacio.");
                for (DetallePedido d : gestor.getCarrito()) System.out.println(" - " + d);
                System.out.printf("Total: S/ %.2f%n", gestor.totalCarrito());
                break;
            case 4: {
                System.out.println("Item actual: " + gestor.getCarrito().cursorActual());
                System.out.print("(a)nterior o (s)iguiente: ");
                String d = sc.nextLine();
                System.out.println("Item: " + (d.equalsIgnoreCase("a")
                        ? gestor.getCarrito().retroceder() : gestor.getCarrito().avanzar()));
                break;
            }
            case 5: {
                System.out.print("Sucursal (0=Hunter,1=Miraflores,2=Yanahuara): ");
                int s = leerEntero();
                System.out.print("¿Urgente? (s/n): ");
                Pedido.Prioridad pr = sc.nextLine().equalsIgnoreCase("s")
                        ? Pedido.Prioridad.URGENTE : Pedido.Prioridad.NORMAL;
                try {
                    Pedido p = gestor.confirmarPedido(cliente, s, pr);
                    System.out.println(p != null ? "Creado: " + p : "Carrito vacio.");
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                break;
            }
            case 6: {
                Pedido p = gestor.procesarSiguiente();
                System.out.println(p != null ? "Procesando: " + p : "No hay pedidos en cola.");
                break;
            }
            case 7:
                cliente.getHistorialPedidos().ordenar((a, b) -> Double.compare(a.calcularTotal(), b.calcularTotal()));
                if (cliente.getHistorialPedidos().estaVacia()) System.out.println("Sin pedidos.");
                for (Pedido p : cliente.getHistorialPedidos()) System.out.println(" - " + p);
                break;
            default: System.out.println("Opcion invalida.");
        }
    }

    static void menuConsultas() {
        System.out.println("\n-- Consultas con arboles --");
        System.out.println("1. Buscar pedido por ID (AVL)");
        System.out.println("2. Productos ordenados por codigo (inorden BST)");
        System.out.println("3. Recorridos del BST (pre/in/post)");
        System.out.println("4. Pedidos ordenados por ID (inorden AVL)");
        System.out.print("Opcion: ");
        int op = leerEntero();
        switch (op) {
            case 1: {
                System.out.print("ID: ");
                Pedido p = gestor.buscarPedido(leerEntero());
                System.out.println(p != null ? p : "No encontrado.");
                break;
            }
            case 2:
                for (Producto p : gestor.getIndiceProductos().enOrden()) System.out.println(" - " + p);
                break;
            case 3:
                imprimirCodigos("Preorden ", gestor.getIndiceProductos().preOrden());
                imprimirCodigos("Inorden  ", gestor.getIndiceProductos().enOrden());
                imprimirCodigos("Postorden", gestor.getIndiceProductos().postOrden());
                System.out.println("Altura del BST: " + gestor.getIndiceProductos().altura());
                break;
            case 4:
                for (Pedido p : gestor.getIndicePedidos().enOrden()) System.out.println(" - " + p);
                break;
            default: System.out.println("Opcion invalida.");
        }
    }

    static void imprimirCodigos(String titulo, java.util.List<Producto> lista) {
        StringBuilder sb = new StringBuilder(titulo + ": ");
        for (Producto p : lista) sb.append(p.getCodigo()).append(' ');
        System.out.println(sb);
    }

    static void menuSucursales() {
        System.out.println("\n-- Sucursales y repartidores --");
        System.out.println("1. Ver matriz de distancias");
        System.out.println("2. Costo de envio");
        System.out.println("3. Asignar repartidor (turno circular)");
        System.out.print("Opcion: ");
        int op = leerEntero();
        switch (op) {
            case 1:
                gestor.getSucursales().imprimir();
                System.out.println("¿Simetrica? " + gestor.getSucursales().esSimetrica());
                break;
            case 2:
                System.out.print("Origen (0-2): "); int o = leerEntero();
                System.out.print("Destino (0-2): "); int d = leerEntero();
                System.out.print("Costo por km: "); double k = leerDouble();
                System.out.printf("Costo: S/ %.2f%n", gestor.getSucursales().calcularCostoEnvio(o, d, k));
                break;
            case 3:
                System.out.println("Repartidor: " + gestor.asignarRepartidor());
                break;
            default: System.out.println("Opcion invalida.");
        }
    }

    static void menuDemos() {
        System.out.println("\n-- Demostraciones del silabo --");
        System.out.println("1. Arreglos 1D: comparar, clonar, fusionar");
        System.out.println("2. Matrices: triangular, tridiagonal, simetrica, transpuesta, determinante, inversa");
        System.out.println("3. Pila y cola con arreglos");
        System.out.println("4. Arbol AVL: rotaciones");
        System.out.print("Opcion: ");
        int op = leerEntero();
        switch (op) {
            case 1: demoArreglos(); break;
            case 2: demoMatrices(); break;
            case 3: demoPilaCola(); break;
            case 4: demoAVL(); break;
            default: System.out.println("Opcion invalida.");
        }
    }

    static void demoArreglos() {
        CatalogoProductos a = gestor.getCatalogo();
        Producto[] copia = a.copiar();
        System.out.println("Copia independiente (clonacion) con " + copia.length + " productos.");
        CatalogoProductos b = new CatalogoProductos(50);
        for (Producto p : copia) b.insertar(p);
        System.out.println("¿Catalogo igual a su copia? " + a.comparar(b));
        b.insertar(new Producto("P900", "Cable HDMI", 25, 100, "Accesorios"));
        System.out.println("Tras agregar un producto a la copia, ¿iguales? " + a.comparar(b));
        Producto[] fusion = CatalogoProductos.fusionar(a.getProductos(), b.getProductos());
        System.out.println("Fusion de ambos arreglos: " + fusion.length + " elementos.");
    }

    static void demoMatrices() {
        MatrizOperaciones inf = new MatrizOperaciones(new double[][]{{4, 0, 0}, {2, 5, 0}, {1, 3, 6}});
        System.out.println("Matriz A:"); inf.imprimir();
        System.out.println("Triangular inferior: " + inf.esTriangularInferior());
        System.out.println("Triangular superior: " + inf.esTriangularSuperior());
        System.out.println("Determinante: " + inf.determinante());
        System.out.println("Transpuesta (triangular superior ahora: " + inf.transponer().esTriangularSuperior() + "):");
        inf.transponer().imprimir();
        MatrizOperaciones inv = inf.invertir();
        System.out.println("Inversa:");
        if (inv != null) inv.imprimir();

        MatrizOperaciones tri = new MatrizOperaciones(new double[][]{
                {2, 1, 0, 0}, {1, 2, 1, 0}, {0, 1, 2, 1}, {0, 0, 1, 2}});
        System.out.println("\nMatriz B:"); tri.imprimir();
        System.out.println("Tridiagonal: " + tri.esTridiagonal() + " | Simetrica: " + tri.esSimetrica());

        MatrizOperaciones asim = new MatrizOperaciones(new double[][]{{1, 2}, {3, 4}});
        System.out.println("\nMatriz C simetrica? " + asim.esSimetrica() + " (asimetrica)");
    }

    static void demoPilaCola() {
        PilaArreglo<String> pila = new PilaArreglo<>(5);
        pila.push("A"); pila.push("B"); pila.push("C");
        System.out.println("Pila (arreglo) pop: " + pila.pop() + ", " + pila.pop() + ", " + pila.pop());
        ColaArreglo<String> cola = new ColaArreglo<>(5);
        cola.enqueue("1"); cola.enqueue("2"); cola.enqueue("3");
        System.out.println("Cola (arreglo) dequeue: " + cola.dequeue() + ", " + cola.dequeue() + ", " + cola.dequeue());
    }

    static void demoAVL() {
        ArbolAVL<Integer> avl = new ArbolAVL<>();
        for (int i = 1; i <= 7; i++) avl.insertar(i); 
        System.out.println("Insertados 1..7 en orden. Rotaciones: " + avl.getRotaciones()
                + " | Altura: " + avl.getAltura() + " (sin balanceo seria 7)");
        System.out.println("Inorden: " + avl.enOrden());
        avl.eliminar(4);
        System.out.println("Tras eliminar 4 -> Inorden: " + avl.enOrden() + " | Altura: " + avl.getAltura());
    }

    static int leerEntero() {
        while (true) {
            String linea = sc.nextLine().trim();
            try { return Integer.parseInt(linea); }
            catch (NumberFormatException e) { System.out.print("Ingrese un numero entero: "); }
        }
    }

    static double leerDouble() {
        while (true) {
            String linea = sc.nextLine().trim();
            try { return Double.parseDouble(linea); }
            catch (NumberFormatException e) { System.out.print("Ingrese un numero: "); }
        }
    }

    static void menuReportes() {
        System.out.println("\n=================================");
        System.out.println("       REPORTES DEL SISTEMA");
        System.out.println("=================================");

        Producto[] productos = gestor.getCatalogo().getProductos();

        double valorInventario = 0;
        int agotados = 0;
        int pocoStock = 0;

        System.out.println("\n--- INVENTARIO ---");

        for (Producto p : productos) {
            valorInventario += p.getPrecio() * p.getStock();
            if (p.getStock() == 0) {
                agotados++;
                System.out.println("AGOTADO: " + p.getNombre());
            } else if (p.getStock() <= 5) {
                pocoStock++;
                System.out.println("POCO STOCK: " + p.getNombre()
                        + " | Unidades: " + p.getStock());
            }
        }

        System.out.println("\nProductos registrados: " + productos.length);
        System.out.printf("Valor del inventario: S/ %.2f%n", valorInventario);
        System.out.println("Productos agotados: " + agotados);
        System.out.println("Productos con poco stock: " + pocoStock);
        System.out.println("\n--- PEDIDOS ---");

        java.util.List<Pedido> pedidos =
                gestor.getIndicePedidos().enOrden();

        int normales = 0;
        int urgentes = 0;

        double totalVentas = 0;

        for (Pedido p : pedidos) {

            totalVentas += p.calcularTotal();

            if (p.getPrioridad() == Pedido.Prioridad.NORMAL) {
                normales++;
            } else {
                urgentes++;
            }
        }

        System.out.println("Total de pedidos registrados: " + pedidos.size());
        System.out.println("Pedidos normales registrados: " + normales);
        System.out.println("Pedidos urgentes registrados: " + urgentes);
        System.out.println("Pedidos normales pendientes: "  + gestor.getPendientesNormales());
        System.out.println("Pedidos urgentes pendientes: "  + gestor.getPendientesUrgentes());
        System.out.printf("Importe total de pedidos registrados: S/ %.2f%n", totalVentas);

        System.out.println("\n=================================");
        System.out.println("       FIN DEL REPORTE");
        System.out.println("=================================");
    }
}
