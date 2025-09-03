/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiendaderopam;

import java.io.*;
import java.util.*;
import tiendaderopam.persistencia.*;
import tiendaderopam.commands.*;
import tiendaderopam.descuentos.*;
import tiendaderopam.modelo.*;
import tiendaderopam.vistas.*;
import tiendaderopam.controller.*;
/**
 *
 * @author marco
 */

import java.util.Scanner;

public class TiendaDeRopaM {

    private static Scanner scanner = new Scanner(System.in);
    private static List<Producto> productos = new ArrayList<>();
    private static List<Producto> carrito = new ArrayList<>();

    public static void main(String[] args) {
        productos = ProductoRepositorio.cargarProductos();
        boolean salir = false;

        while (!salir) {
            System.out.println("\n===== TIENDA DE ROPA ONLINE =====");
            System.out.println("1. Ver productos");
            System.out.println("2. Agregar al carrito");
            System.out.println("3. Ver carrito");
            System.out.println("4. Pagar (generar boleta)");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 ->
                    mostrarProductos();
                case 2 ->
                    agregarAlCarrito();
                case 3 ->
                    mostrarCarrito();
                case 4 ->
                    pagar();
                case 5 -> {
                    ProductoRepositorio.guardarProductos(productos);
                    salir = true;
                }
                default ->
                    System.out.println(" Opcion invalida.");
            }
        }
    }

    private static void mostrarProductos() {
        System.out.println("\n--- Lista de Productos ---");
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            System.out.println((i + 1) + ". " + p.getCategoria() + " - " + p.getNombre() + " $" + p.getPrecio());
        }
    }

    private static void agregarAlCarrito() {
        mostrarProductos();
        System.out.print("Ingrese el numero del producto: ");
        int num = scanner.nextInt();
        scanner.nextLine();
        if (num > 0 && num <= productos.size()) {
            carrito.add(productos.get(num - 1));
            System.out.println(" Producto añadido al carrito.");
        } else {
            System.out.println(" Numero invalido.");
        }
    }

    private static void mostrarCarrito() {
        if (carrito.isEmpty()) {
            System.out.println("Carrito vacio.");
            return;
        }
        System.out.println("\n--- Carrito de Compras ---");
        for (int i = 0; i < carrito.size(); i++) {
            Producto p = carrito.get(i);
            System.out.println((i + 1) + ". " + p.getNombre() + " - $" + p.getPrecio());
        }
    }

    private static void pagar() {
        if (carrito.isEmpty()) {
            System.out.println("No hay productos en el carrito.");
            return;
        }

        double total = 0;
        DiscountManager dm = DiscountManager.getInstance();

        System.out.println("\n--- Boleta de Venta ---");
        int nroVenta = new Random().nextInt(10000);
        System.out.println("N° Venta: " + nroVenta);

        for (Producto p : carrito) {
            double precioFinal = dm.aplicarDescuento(p.getCategoria(), p.getPrecio());
            System.out.println(p.getNombre() + " - $" + p.getPrecio() + " → con descuento: $" + precioFinal);
            total += precioFinal;
        }

        System.out.println("-------------------------");
        System.out.println("TOTAL A PAGAR: $" + total);
        carrito.clear();
    }
}

