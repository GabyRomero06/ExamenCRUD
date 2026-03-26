/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Factory;

import DAO.DAO;
import Entity.Entity;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author gabri
 */
public class Factory {
    
    DAO conn= new DAO("examena");
            
    Statement st = null;
    ResultSet rs = null;
    Connection c;
    
    public Entity search(int id){
       Entity entity = new Entity();
       
       try{
           
           c = conn.getConn();
           st = c.createStatement();
           rs = st.executeQuery("SELECT * FROM alumnos WHERE dni='" + id + "'");
           
           while(rs.next())
           {
               entity.setId(rs.getInt("id"));
               entity.setNombre(rs.getString("nombre"));
               entity.setApellido(rs.getString("Apellido"));
               entity.setEdad(rs.getInt("edad"));
               entity.setCarrera(rs.getString("carrera"));
               entity.setExist(true);
           }
            
       }catch(Exception e){
           JOptionPane.showMessageDialog(null,"Ocurrio un error en la busqueda: " + e.getMessage());
       }
       
       return entity;
    }
    
    public boolean insert(Entity entity){
        boolean success=false;
        String query="";
        
        try{
            c= conn.getConn();
            st=c.createStatement();
            
            query+="INSERT INTO examena(id,nombre,apellido,edad,carrera) VALUES(";
            query+="'"+entity.getId() +"' ";
            query+="'"+entity.getNombre() +"' ";
            query+="'"+entity.getApellido()+"'";
            query+=""+entity.getEdad() +"";
            query+=""+entity.getCarrera()+"'";
            query+=")";

            st.execute(query);
            success=true;
                 
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Ocurrio un error al insertar:" +e.getMessage());
        }
        
        return success;
    }
    
    
    public boolean update(Entity entity){
        boolean success=false;
        String query="";
        
        try{
            c=conn.getConn();
            st=c.createStatement();
        
            query+="UPDATE examena SET ";
            query+="dni='"+entity.getId() +"' ";
            query+="nombre='"+entity.getNombre() +"' ";
            query+="apellido='"+entity.getApellido() +"' ";
            query+="edad="+entity.getEdad() +"";
            query+="carrera='"+entity.getCarrera() +"' ";
            query+="WHERE dni='"+entity.getId()+"'";

            st.execute(query);
            success=true;
        
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null,"ocurrio un error al actualizar "+e.getMessage());
        }
        return success;
    }
    
    public boolean delete(int Id){
        boolean success=false;
        String query ="";
        
        try{
            c=conn.getConn();
            st=c.createStatement();
            
            query+="DELETE FROM alumnos WHERE dni="+Id+"";
            
            st.execute(query);
            
            success=true;
            
            
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null,""+e.getMessage());
        }
        return success;
        
    }
    public Connection getConn(){
        return (Connection) conn;
    }
    
}
