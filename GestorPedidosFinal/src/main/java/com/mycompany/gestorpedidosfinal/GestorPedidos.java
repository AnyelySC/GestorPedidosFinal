/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gestorpedidosfinal;

import java.util.Comparator;

public class GestorPedidos {
    private CatalogoProductos catalogo;
    private MatrizSucursales sucursales;
    private ArbolBinarioBusqueda<Producto> indiceProductos = new ArbolBinarioBusqueda<>();
    private ArbolAVL<Pedido> indicePedidos = new ArbolAVL<>();
    private ColaEnlazada<Pedido> colaNormales = new ColaEnlazada<>();
    private ColaPrioridad<Pedido> colaUrgentes = new ColaPrioridad<>(Comparator.comparingInt(Pedido::getId));
    private PilaEnlazada<DetallePedido> historialAcciones = new PilaEnlazada<>();
    private ListaCircular<String> repartidores = new ListaCircular<>();
    private ListaDobleEnlazada<DetallePedido> carrito = new ListaDobleEnlazada<>();
    private int contadorPedidos = 1;

    public GestorPedidos(int capacidadCatalogo, String[] nombresSucursales) {
        catalogo = new CatalogoProductos(capacidadCatalogo);
        sucursales = new MatrizSucursales(nombresSucursales);
    }

    public CatalogoProductos getCatalogo() { return catalogo; }
    public MatrizSucursales getSucursales() { return sucursales; }
    public ArbolBinarioBusqueda<Producto> getIndiceProductos() { return indiceProductos; }
    public ArbolAVL<Pedido> getIndicePedidos() { return indicePedidos; }
    public ListaDobleEnlazada<DetallePedido> getCarrito() { return carrito; }

    public boolean registrarProducto(Producto p) {
        if (!catalogo.insertar(p)) return false;
        indiceProductos.insertar(p);
        return true;
    }

    public boolean eliminarProducto(String codigo) {
        Producto p = catalogo.buscarPorCodigo(codigo);
        if (p == null) return false;
        catalogo.eliminar(codigo);
        indiceProductos.eliminar(p);
        return true;
    }

    public Producto buscarProducto(String codigo) {
        return indiceProductos.buscar(new Producto(codigo, "", 0, 0, ""));
    }

        public void registrarRepartidor(String nombre) { 
            repartidores.agregar(nombre); 
        }
        public String asignarRepartidor() { 
            return repartidores.siguienteTurno(); 
        }

        public void agregarAlCarrito(Producto producto, int cantidad) {
        if (producto == null)
            throw new IllegalArgumentException("Producto no valido.");
        if (cantidad <= 0)
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero.");
        int cantidadActual = 0;
        for (DetallePedido d : carrito) {
            if (d.getProducto().getCodigo().equals(producto.getCodigo())) {
                cantidadActual += d.getCantidad();
            }
        }

        if (cantidadActual + cantidad > producto.getStock()) {
            throw new IllegalArgumentException(
                "Stock insuficiente. Disponible: " +
                (producto.getStock() - cantidadActual)
            );
        }

        DetallePedido nuevo = new DetallePedido(producto, cantidad);

        carrito.insertarFinal(nuevo);
        historialAcciones.push(nuevo);
    }

    public DetallePedido deshacerUltimaAccion() {
        if (historialAcciones.estaVacia()) return null;
        DetallePedido ultimo = historialAcciones.pop();
        carrito.eliminar(ultimo);
        return ultimo;
    }

    public double totalCarrito() {
        double total = 0;
        for (DetallePedido d : carrito) total += d.getSubtotal();
        return total;
    }

    public Pedido confirmarPedido(Cliente cliente,int sucursal,Pedido.Prioridad prioridad) {
        if (carrito.estaVacia())
            return null;
        if (cliente == null || prioridad == null)
            throw new IllegalArgumentException("Datos del pedido invalidos.");
        if (sucursal < 0 ||
            sucursal >= sucursales.getNombres().length) {
            throw new IllegalArgumentException("Sucursal no valida.");
        }

        for (DetallePedido d : carrito) {
            int totalCantidad = 0;
            for (DetallePedido otro : carrito) {
                if (otro.getProducto().getCodigo().equals(d.getProducto().getCodigo())) {
                    totalCantidad += otro.getCantidad();
                }
            }

            if (totalCantidad > d.getProducto().getStock()) {
                throw new IllegalArgumentException(
                    "Stock insuficiente para: " +
                    d.getProducto().getNombre()
                );
            }
        }

        Pedido pedido = new Pedido(
            contadorPedidos++,
            cliente,
            sucursal,
            prioridad
        );

        for (DetallePedido d : carrito) {
            d.getProducto().reducirStock(d.getCantidad());
            pedido.agregarDetalle(
                new DetallePedido(d.getProducto(), d.getCantidad())
            );
        }

        indicePedidos.insertar(pedido);

        cliente.getHistorialPedidos().insertarFinal(pedido);

        if (prioridad == Pedido.Prioridad.URGENTE) {
            colaUrgentes.insertar(pedido);
        } else {
            colaNormales.enqueue(pedido);
        }

        carrito.vaciar();
        while (!historialAcciones.estaVacia()) {
            historialAcciones.pop();
        }
        return pedido;
    }
    
    public Pedido procesarSiguiente() {
        Pedido p;
        if (!colaUrgentes.estaVacia()) p = colaUrgentes.atender();
        else if (!colaNormales.estaVacia()) p = colaNormales.dequeue();
        else return null;
        p.setEstado(Pedido.Estado.EN_PROCESO);
        return p;
    }

    public Pedido buscarPedido(int id) {
        return indicePedidos.buscar(new Pedido(id, null, 0, Pedido.Prioridad.NORMAL));
    }

    public int getPendientesNormales() { 
        return colaNormales.getTamano(); 
    }
    public int getPendientesUrgentes() { 
        return colaUrgentes.getTamano(); 
    }
}
