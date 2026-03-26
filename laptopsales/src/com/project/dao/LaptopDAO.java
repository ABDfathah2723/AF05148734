package com.project.dao;

import com.project.db.DBConnection;
import com.project.model.Laptop;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LaptopDAO {

    // ADD
    public void addLaptop(Laptop laptop) {
        String sql = "INSERT INTO laptops (brand, model, price, quantity) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, laptop.getBrand());
            ps.setString(2, laptop.getModel());
            ps.setDouble(3, laptop.getPrice());
            ps.setInt(4, laptop.getQuantity());

            ps.executeUpdate();
            System.out.println("Laptop added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW
    public List<Laptop> getAllLaptops() {
        List<Laptop> list = new ArrayList<>();
        String sql = "SELECT * FROM laptops";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Laptop l = new Laptop();
                l.setLaptopId(rs.getInt("laptop_id"));
                l.setBrand(rs.getString("brand"));
                l.setModel(rs.getString("model"));
                l.setPrice(rs.getDouble("price"));
                l.setQuantity(rs.getInt("quantity"));
                list.add(l);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public void updateLaptop(int id, double price, int quantity) {
        String sql = "UPDATE laptops SET price=?, quantity=? WHERE laptop_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, quantity);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("Laptop updated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteLaptop(int id) {
        String sql = "DELETE FROM laptops WHERE laptop_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Laptop deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}