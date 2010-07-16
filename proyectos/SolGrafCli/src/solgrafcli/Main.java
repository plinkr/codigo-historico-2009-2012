/*
 * Main.java
 * 
 * Copyright (C) 2010 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "xkill".
 * 
 * "xkill" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "xkill" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "xkill".  If not, see <http ://www.gnu.org/licenses/>.
 */

package solgrafcli;

import java.sql.*;

/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
  try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection("jdbc:sqlite:/home/under/Desktop/trabajo social/soluciongrafica.sqlite");

            Statement stat = conn.createStatement();
            stat.execute("DELETE FROM autores");

            PreparedStatement prep = conn.prepareStatement("INSERT INTO autores (id_autor,nombre) VALUES (?, ?);");
            prep.setInt(1,1);
            prep.setString(2,"Deitel");
            prep.addBatch();
            prep.setInt(1,2);
            prep.setString(2,"Ceballos");
            prep.addBatch();
            prep.setInt(1,3);
            prep.setString(2,"Joyanes Aguilar");
            prep.addBatch();
            prep.setInt(1, 4);
            prep.setString(2,"Aliet");
            prep.addBatch();

            conn.setAutoCommit(false);
            prep.executeBatch();
            conn.setAutoCommit(true);

            ResultSet rs = stat.executeQuery("SELECT * FROM autores;");
            while (rs.next()) {
                System.out.println("ID_AUTOR...: " + rs.getString("id_autor"));
                System.out.println("NOMBRE.....: " + rs.getString("nombre"));
                System.out.println("-----------------------------------");
            }
            rs.close();
            stat.close();
            conn.close();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

}
