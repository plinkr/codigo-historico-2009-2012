/*
 * ManipularUsuarios.java
 * 
 * Copyright (C) 2010 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "Solucion Grafica".
 * 
 * "Solucion Grafica" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "Solucion Grafica" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "Solucion Grafica".  If not, see <http ://www.gnu.org/licenses/>.
 */

package solgrafica;

import java.sql.*;

/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class ManipularUsuarios {

    private Connection conn;
//    private Statement stat;
//    private ResultSet rs;

    public ManipularUsuarios() {
        try {
         Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:lib/soluciongrafica.sqlite");

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public boolean loguearse(String usuario, String password) {
        try {
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("SELECT username,userpass FROM users;");
            while (rs.next()) {
                if (usuario.equalsIgnoreCase(rs.getString("username")) && password.equals(rs.getString("userpass"))) {
                    System.out.println("OK!");
                    System.out.println("Usuario logueado...: " + rs.getString("username"));
                      rs.close();
                      stat.close();
                      this.addLogin2Log(usuario);
                      // conn.close(); //si cierro ahora debajo no puedo annadir al log con el metodo addLogin2Log...
                    return true;
                }

            }
            rs.close();
            stat.close();
            conn.close(); 
            return false;
        } catch (SQLException ex) {
            return false;
        }
    }

    public boolean crearUsuarioNuevo(String usuario, String password) {
 try {
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("SELECT username FROM users;");
            while (rs.next()) {
                if (usuario.equalsIgnoreCase(rs.getString("username"))) {
                  Mensajes.mError("El usuario que desea crear ya existe,\npor favor escoja otro...", "ERROR: Usuario existente!");
                  rs.close();
                  stat.close();
                    return false;
                }

            }
            PreparedStatement prep = conn.prepareStatement("INSERT INTO users (username,userpass) VALUES (?, ?);");
            prep.setString(1,usuario);
            prep.setString(2,password);
            prep.addBatch();

            conn.setAutoCommit(false);
            prep.executeBatch();
            conn.setAutoCommit(true);
            Mensajes.mInfo("El usuario: "+usuario+" se añadió satisfactoriamente!\nAhora se le logueará automáticamente.", "Usuario añadido!");

            rs.close();
            stat.close();
                this.addLogin2Log(usuario);
//            conn.close(); si cierro ahora debajo no puedo annadir al log con el metodo addLogin2Log [NullPointerEx]...
            return true;

        } catch (SQLException ex) {
           return false;
        }
    }

    public boolean cambiarPasswd(String claveVieja, String claveNueva) {
        try {
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("SELECT username,userpass FROM users;");
            while (rs.next()) {
                if (DatosUser.usuario.equalsIgnoreCase(rs.getString("username")) && claveVieja.equals(rs.getString("userpass"))) {
             stat.executeUpdate("UPDATE users SET userpass = '"+claveNueva+"' WHERE username = '"+DatosUser.usuario+"' AND userpass = '"+claveVieja+"';");
//                    Mensajes.mInfo("La clave se cambio satisfactoriamente!", "Clave cambiada!");
                      rs.close();
                      stat.close();
                      conn.close();
                    return true;
                }
                    
            }
//            Mensajes.mError("La contraseña es incorrecta...\npor favor pruebe de nuevo.", "ERROR: Contraseña incorrecta!");
            rs.close();
            stat.close();
            conn.close();
            return false;
        } catch (SQLException ex) {
            System.out.println(ex.toString());
            return false;
        }
        
    }

    public boolean addLogin2Log(String usuario) {
        try {
            PreparedStatement prep = conn.prepareStatement("INSERT INTO log (username) VALUES (?);");
            prep.setString(1,usuario);
            prep.addBatch();

            conn.setAutoCommit(false);
            prep.executeBatch();
            conn.setAutoCommit(true);

            conn.close();
        } catch (SQLException ex) {
            return false;
        }
        return true;
    }

    public void limpiarTrazas() {
         try {
            Statement stat = conn.createStatement();
            stat.executeQuery("DELETE FROM \"main\".\"log\"");

            stat.close();
            conn.close();
         } catch (SQLException ex) {
                 return;
         }
    }

    public void extraeLogs() {
        try {
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("SELECT username,fecha,hora FROM log;");
            int i = 0;
            while (rs.next()) {
                TrazasJDialog.jTable1.setValueAt(rs.getString("username"), i, 0);
                TrazasJDialog.jTable1.setValueAt(rs.getString("fecha"), i, 1);
                TrazasJDialog.jTable1.setValueAt(rs.getString("hora"), i, 2);
//                TrazasJDialog.jTable1.
                     i++;
                }
            rs.close();
            stat.close();
            conn.close();
        } catch (SQLException ex) {
            return;
        }
    }

    public void extraeUsers() {
        try {
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("SELECT username,user_id FROM users;");
            int i = 0;
            while (rs.next()) {
                AdminUserJDialog1.jTable1.setValueAt(rs.getString("username"), i, 0);
                AdminUserJDialog1.jTable1.setValueAt(rs.getString("user_id"), i, 1);
                i++;
                }
            rs.close();
            stat.close();
            conn.close();
        } catch (SQLException ex) {
            return;
        }
    }

    public void borrarUser(String username) {
                try {
            Statement stat = conn.createStatement();
            stat.executeQuery("DELETE FROM \"main\".\"users\" WHERE username = \""+username+"\";");

            stat.close();
            conn.close();
         } catch (SQLException ex) {
                 return;
         }
    }

    public int extraeTablaLength(String tabla) {

        try {
            Statement stat = conn.createStatement();
            ResultSet rs = stat.executeQuery("SELECT COUNT(*) FROM "+tabla+";");
             rs.next();
             int rowCount = rs.getInt(1);

            rs.close();
            stat.close();
            return rowCount;
        } catch (SQLException ex) {
            return 0;
        }
    }
}
