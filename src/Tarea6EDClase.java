/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author sjesu
 */
public class Tarea6EDClase {
    private static final int MINIMO_PRODUCTOS_DESCUENTO = 3;

    public void aplicarDescuento(double precioProducto, int numProductos) {
        double Total;

        if (numProductos > MINIMO_PRODUCTOS_DESCUENTO)
            precioProducto -= 5;

        if (numProductos != 0) {
            Total = precioProducto * 0.8;
            mostrarResultado(Total);
        } else {
            Total = precioProducto * 0.95;
            mostrarResultado(Total);
        }
    }

    private void mostrarResultado(double total) {
        System.out.println("El total a pagar es:" + total);
        System.out.println("Enviado");
    }
}