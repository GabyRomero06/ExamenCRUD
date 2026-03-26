/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.*;
/**
 *
 * @author gabri
 */
public class DAO {
    
    Connection conn;
    
    public DAO(String dbName){
        
        try{
            String Driver = "com.mysql.cj.jdbc.Driver";
            System.out.println("=> Cargando Driver");
            
            Class.forName(Driver);
            System.out.println("=> Driver OK");
            
            String url="jdbc:mysql://localhost/" + dbName;
            String user="root";
            String Password="";
            
            System.out.println("=> Conectando a la BD");
            
            conn= DriverManager.getConnection(url, user, Password);
            
            System.out.println("=> Conectado a la BD");
            
        }catch(Exception e){
            System.out.println("Error al conectar con bd: " + e.toString());
            
        }
    }
    
    public Connection getConn(){
        return conn;
        
    }
    
}
