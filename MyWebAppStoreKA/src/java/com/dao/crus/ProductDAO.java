package com.dao.crus;

import StoreDB.pck.myapp.Database;
import modelStore.pck.myapp.Product;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class ProductDAO {

    public void insertar(Product p) {
        try {
            Connection con = Database.conectar();
            Statement st = con.createStatement();

            String sql = "INSERT INTO products(nombre, precio, stock) VALUES ('"
                    + p.nombre + "','" + p.precio + "','" + p.stock + "')";

            st.executeUpdate(sql);

        } catch (Exception e) {
            System.out.println("Error al insertar");
        }
    }

    public ArrayList<Product> listar() {
        ArrayList<Product> lista = new ArrayList<>();

        try {
            Connection con = Database.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while (rs.next()) {
                Product p = new Product();
                p.id = rs.getInt("id");
                p.nombre = rs.getString("nombre");
                p.precio = rs.getString("precio");
                p.stock = rs.getString("stock");
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("Error al listar");
        }

        return lista;
    }
}