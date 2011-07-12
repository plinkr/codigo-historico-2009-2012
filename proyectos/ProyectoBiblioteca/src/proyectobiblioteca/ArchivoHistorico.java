/*
 * ArchivoHistorico.java
 * 
 * Copyright (C) 2011 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "Proyecto Biblioteca para BD".
 * 
 * "Proyecto Biblioteca para BD" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "Proyecto Biblioteca para BD" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "Proyecto Biblioteca para BD".  If not, see <http ://www.gnu.org/licenses/>.
 */

package proyectobiblioteca;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class ArchivoHistorico {

    public static void ActualizarArchivoHistorico() {
        try {
        Connection conn = ProyectoBibliotecaView.conexionEstaticaGlobal.getConexion();
        CallableStatement callStat = conn.prepareCall("{call actualizar_archivo_historico()}");

	ResultSet rs = callStat.executeQuery();

        rs.next();
            if (rs.getBoolean(1)) {
                ActualizarArchivoHistorico();

            } else {
            Mensajes.mInfo("Ya está actualizado!", "El Archivo Histórico está actualizado");
            return;
        }
        } catch(Exception ex){
             Mensajes.mError("Acción fallida: " + ex.getMessage(),"Error en la ejecución de la función:");

        }
    }

    public static void ListarArchivoHistorico() {
    try {
        Connection conn = ProyectoBibliotecaView.conexionEstaticaGlobal.getConexion();
        PreparedStatement prepStat = conn.prepareStatement("SELECT ehistorico.ci_usuario, ehistorico.nombre_usuario, " +
                                                           "ehistorico.direccion_usuario, ehistorico.fecha_vencimiento " +
                                                            "FROM ehistorico");

	ResultSet rs = prepStat.executeQuery();

        
        int i = 0;
//        int n = 0;
        while (rs.next()) {
                ListaArchivoHistoricoJDialog.jTable1.setValueAt(rs.getString("ci_usuario"), i, 0);
                ListaArchivoHistoricoJDialog.jTable1.setValueAt(rs.getString("nombre_usuario"), i, 1);
                ListaArchivoHistoricoJDialog.jTable1.setValueAt(rs.getString("direccion_usuario"), i, 2);
                ListaArchivoHistoricoJDialog.jTable1.setValueAt(rs.getString("fecha_vencimiento"), i, 3);
                i++;
//            n++;
        }
//        if (n == 0) {
//            Mensajes.mInfo("El Archivo Histórico esta vacío!", "El Archivo Histórico está vacío!");
//            return 0;
//        }
//        return n;
        } catch(Exception ex){
             Mensajes.mError("Acción fallida: " + ex.getMessage(),"Error en la ejecución de la función:");
//             return 0;
        }
    }
        public static int extraeTablaLength(String tabla) {

        try {
            Connection conn = ProyectoBibliotecaView.conexionEstaticaGlobal.getConexion();
            PreparedStatement prepStat = conn.prepareStatement("SELECT COUNT(*) FROM "+tabla);

            ResultSet rs = prepStat.executeQuery();
             rs.next();
             int rowCount = rs.getInt(1);

             return rowCount;
        } catch (Exception ex) {
           Mensajes.mError("Acción fallida: " + ex.getMessage(),"Error en la ejecución de la función:");
           return 0;
        }
    }

}
