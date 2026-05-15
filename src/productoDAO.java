/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class productoDAO {

    public boolean guardarProducto(producto producto) {
        String sql = "INSERT INTO PRODUCTO "
                + "(nombre, descripcion, precio_compra, precio_venta, stock, id_categoria, id_proveedor) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection conexion = conexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecioCompra());
            ps.setDouble(4, producto.getPrecioVenta());
            ps.setInt(5, producto.getStock());
            ps.setInt(6, producto.getIdCategoria());
            ps.setInt(7, producto.getIdProveedor());

            ps.executeUpdate();

            System.out.println("Producto guardado correctamente");
            return true;

        } catch (SQLException e) {
            System.out.println("Error al guardar producto: " + e.getMessage());
            return false;
            
        }
    }
    public void listarProductos() {
    String sql = "SELECT * FROM PRODUCTO";

    try {
        Connection conexion = conexionBD.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        System.out.println("LISTADO DE PRODUCTOS");
        System.out.println("-----------------------------");

        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id_producto"));
            System.out.println("Nombre: " + rs.getString("nombre"));
            System.out.println("Descripción: " + rs.getString("descripcion"));
            System.out.println("Precio compra: " + rs.getDouble("precio_compra"));
            System.out.println("Precio venta: " + rs.getDouble("precio_venta"));
            System.out.println("Stock: " + rs.getInt("stock"));
            System.out.println("Categoría: " + rs.getInt("id_categoria"));
            System.out.println("Proveedor: " + rs.getInt("id_proveedor"));
            System.out.println("-----------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error al listar productos: " + e.getMessage());
    }
}
    public boolean actualizarProducto(producto producto) {
    String sql = "UPDATE PRODUCTO SET nombre=?, descripcion=?, precio_compra=?, precio_venta=?, stock=?, id_categoria=?, id_proveedor=? WHERE id_producto=?";

    try {
        Connection conexion = conexionBD.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setString(1, producto.getNombre());
        ps.setString(2, producto.getDescripcion());
        ps.setDouble(3, producto.getPrecioCompra());
        ps.setDouble(4, producto.getPrecioVenta());
        ps.setInt(5, producto.getStock());
        ps.setInt(6, producto.getIdCategoria());
        ps.setInt(7, producto.getIdProveedor());
        ps.setInt(8, producto.getIdProducto());

        ps.executeUpdate();

        System.out.println("Producto actualizado correctamente");
        return true;

    } catch (SQLException e) {
        System.out.println("Error al actualizar producto: " + e.getMessage());
        return false;
    }
}
    public boolean eliminarProducto(int idProducto) {
    String sql = "DELETE FROM PRODUCTO WHERE id_producto=?";

    try {
        Connection conexion = conexionBD.conectar();
        PreparedStatement ps = conexion.prepareStatement(sql);

        ps.setInt(1, idProducto);

        ps.executeUpdate();

        System.out.println("Producto eliminado correctamente");
        return true;

    } catch (SQLException e) {
        System.out.println("Error al eliminar producto: " + e.getMessage());
        return false;
    }
}
}