package com.empapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmployeeDaoImpl implements EmployeeDaoIntrf {

    Connection con;

    // ================== INSERT ==================
    @Override
    public void createEmployee(Employee emp) {
        con = DBConnection.createDBConnection();

        String query = "INSERT INTO employees (name, salary, age) VALUES (?, ?, ?)";

        try {
            PreparedStatement pstm = con.prepareStatement(query);

            pstm.setString(1, emp.getName());
            pstm.setDouble(2, emp.getSalary());
            pstm.setInt(3, emp.getAge());

            int cnt = pstm.executeUpdate();
            if (cnt != 0) {
                System.out.println("Employee Inserted Successfully !!!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================== SHOW ALL ==================
    @Override
    public void showAllEmployee() {
        con = DBConnection.createDBConnection();

        String query = "SELECT * FROM employees";

        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\nEmployee Details");
            System.out.println("-----------------------------------------");
            System.out.format("%s\t%s\t%s\t%s\n", "ID", "Name", "Salary", "Age");
            System.out.println("-----------------------------------------");

            while (rs.next()) {
                System.out.format("%d\t%s\t%.2f\t%d\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary"),
                        rs.getInt("age"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================== SHOW BY ID ==================
    @Override
    public void showEmployeeBasedOnID(int id) {
        con = DBConnection.createDBConnection();

        String query = "SELECT * FROM employees WHERE id = ?";

        try {
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setInt(1, id);

            ResultSet rs = pstm.executeQuery();

            if (rs.next()) {
                System.out.println("\nEmployee Details");
                System.out.println("-----------------------------------------");
                System.out.println("ID     : " + rs.getInt("id"));
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Salary : " + rs.getDouble("salary"));
                System.out.println("Age    : " + rs.getInt("age"));
            } else {
                System.out.println("Employee not found with ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================== UPDATE ==================
    @Override
    public void updateEmployee(int id, String name) {
        con = DBConnection.createDBConnection();

        String query = "UPDATE employees SET name = ? WHERE id = ?";

        try {
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setString(1, name);
            pstm.setInt(2, id);

            int cnt = pstm.executeUpdate();
            if (cnt != 0) {
                System.out.println("Employee updated successfully !!!");
            } else {
                System.out.println("Employee not found with ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================== DELETE ==================
    @Override
    public void deleteEmployee(int id) {
        con = DBConnection.createDBConnection();

        String query = "DELETE FROM employees WHERE id = ?";

        try {
            PreparedStatement pstm = con.prepareStatement(query);
            pstm.setInt(1, id);

            int cnt = pstm.executeUpdate();
            if (cnt != 0) {
                System.out.println("Employee Deleted Successfully !!!");
            } else {
                System.out.println("Employee not found with ID: " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
