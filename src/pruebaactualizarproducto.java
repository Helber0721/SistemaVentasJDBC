/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PERSONAL
 */
public class pruebaactualizarproducto {
  
    public static void main(String[] args) {

        producto p = new producto(
                "Arroz Diana Premium",
                "Arroz blanco premium por libra",
                2600,
                3800,
                30,
                3,
                1
        );

        p.setIdProducto(1);

        productoDAO dao = new productoDAO();
        dao.actualizarProducto(p);
    }
}

