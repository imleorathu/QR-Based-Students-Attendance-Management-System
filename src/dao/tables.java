/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Vishwa
 */
public class tables {
    public static void main(String[] args) {
        try {
            Connection con = ConnectionProvider.getConnection();
            if (con != null) {
                System.out.println("Connected to the database successfully!");
                // Perform your database operations here
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
