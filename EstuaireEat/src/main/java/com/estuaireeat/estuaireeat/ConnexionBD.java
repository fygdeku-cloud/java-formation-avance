/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.estuaireeat.estuaireeat;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author fygdev
 */
public class ConnexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/estuaire_eat?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection connection = null;
    
    public static Connection getConnection() throws SQLException{
        if(connection == null){
            try{
//                Class.forName("Com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Connexion reussie");
            }catch(SQLException e){
                System.out.println(e.getMessage());
                e.printStackTrace();
            } 
//            catch (ClassNotFoundException ex) {
//                System.getLogger(ConnexionBD.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
//            } 
        }
        return connection;
    }
    
    public static void closeConnection(){
        if(connection != null){
            try{
                connection.close();
                connection=null;
            }catch(SQLException e){
                System.out.println(e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
