package com.jdbc.bloodbank.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.jdbc.bloodbank.controller.ConnectionFactory;
import com.jdbc.bloodbank.exception.DonorNotFoundException;
import com.jdbc.bloodbank.model.Donor;

public class DonorDaoImpl implements DonorDao {

    @Override
    public void save(Donor donor) {

        String sqlQuery =
            "insert into donors(id,name,age,gender,blood_group,phone,address) values(?,?,?,?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlQuery)) {

            ps.setInt(1, donor.getId());
            ps.setString(2, donor.getName());
            ps.setInt(3, donor.getAge());
            ps.setString(4, donor.getGender());
            ps.setString(5, donor.getBloodGroup());
            ps.setString(6, donor.getPhone());
            ps.setString(7, donor.getAddress());

            ps.executeUpdate();
            System.out.println("Donor saved : " + donor);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Donor> findAll() {

        List<Donor> list = new ArrayList<>();
        String sqlQuery = "select * from donors";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sqlQuery)) {

            while (rs.next()) {
                list.add(
                    new Donor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("blood_group"),
                        rs.getString("phone"),
                        rs.getString("address")
                    )
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public Donor findById(int id) throws DonorNotFoundException {

        String sqlQuery = "select * from donors where id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlQuery)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Donor(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("blood_group"),
                        rs.getString("phone"),
                        rs.getString("address")
                );
            } else {
                throw new DonorNotFoundException(
                    "Donor id not found : " + id
                );
            }

        } catch (SQLException e) {
            throw new DonorNotFoundException(
                "Database error : " + e.getMessage()
            );
        }
    }

    @Override
    public void update(Donor donor) throws DonorNotFoundException {

        String sqlQuery =
            "update donors set name=?, age=?, gender=?, blood_group=?, phone=?, address=? where id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlQuery)) {

            ps.setString(1, donor.getName());
            ps.setInt(2, donor.getAge());
            ps.setString(3, donor.getGender());
            ps.setString(4, donor.getBloodGroup());
            ps.setString(5, donor.getPhone());
            ps.setString(6, donor.getAddress());
            ps.setInt(7, donor.getId());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new DonorNotFoundException(
                    "ID not found for update : " + donor.getId()
                );
            } else {
                System.out.println("Updated : " + donor);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteById(int id) throws DonorNotFoundException {

        String sqlQuery = "delete from donors where id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlQuery)) {

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new DonorNotFoundException(
                    "ID not found for delete : " + id
                );
            } else {
                System.out.println("Deleted donor ID : " + id);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
