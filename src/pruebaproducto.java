/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PERSONAL
 */
public class pruebaproducto {

    public static void main(String[] args) {

        producto p = new producto(
                "Arroz Diana",
                "Arroz blanco por libra",
                2500,
                3500,
                20,
                3,
                1
        );

         productoDAO dao = new productoDAO();
        dao.guardarProducto(p);
    }
}
