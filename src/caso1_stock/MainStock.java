/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso1_stock;

public class MainStock {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        Producto p1 = new Producto("P001", "Arroz", 1200, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Televisor", 2500, 10, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Remera", 1500, 30, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Cafetera", 1800, 15, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Leche", 500, 40, CategoriaProducto.ALIMENTOS);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        System.out.println("=== Listado de Productos ===");
        inventario.listarProductos();

        System.out.println("\n=== Buscar Producto P002 ===");
        Producto buscado = inventario.buscarProductoPorId("P002");
        if (buscado != null) buscado.mostrarInfo();

        System.out.println("\n=== Filtrar por categoría ELECTRONICA ===");
        inventario.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);

        System.out.println("\n=== Eliminar producto P005 ===");
        inventario.eliminarProducto("P005");
        inventario.listarProductos();

        System.out.println("\n=== Actualizar stock P003 ===");
        inventario.actualizarStock("P003", 50);
        inventario.listarProductos();

        System.out.println("\n=== Total de stock ===");
        System.out.println(inventario.obtenerTotalStock());

        System.out.println("\n=== Producto con mayor stock ===");
        Producto mayor = inventario.obtenerProductoConMayorStock();
        if (mayor != null) mayor.mostrarInfo();

        System.out.println("\n=== Filtrar productos precio entre 1000 y 3000 ===");
        inventario.filtrarProductosPorPrecio(1000, 3000);

        System.out.println("\n=== Categorías disponibles ===");
        inventario.mostrarCategoriasDisponibles();
    }
}
