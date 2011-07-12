/*
 * ConexionManejoBD.java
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

import java.sql.*;
/**
 * Clase que hace la conexion a la BD
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class ConexionManejoBD {
    /**
     * nombreHost: Variable que almacena el nombre del Host a donde se hace la conexión
     * usuario: Variable que almacena el nombre de usuario.
     * clave: Variable que almacena la contraseña
     * cadenaConexion: Variable que almacena la cadena de conexión.
     */
    private String nombreHost;
    private String usuario;
    private String clave;
    private String cadenaConexion;
    private String nombreBD;
    private Connection objetoConexion = null;

     /**
     * Constructor de la clase ConexionManejoBD.
     * @param nombreHost Nombre de la PC a la cual se hará la conexión
     * @param usuario Usuario bajo el cual se realizará la conexión
     * @param clave Contraseña bajo la cual se realizará la conexión
      * @param nombreBD Nombre de la Base de Datos a la que se realizará la conexión
     */
    public ConexionManejoBD(String nombreHost, String usuario, String clave, String nombreBD) {
        this.nombreHost = nombreHost;
        this.usuario = usuario;
        this.clave = clave;
        this.nombreBD = nombreBD;
        this.objetoConexion = this.Conexion();
    }

    /**
     * Método público que devuelve el objeto Conexión.
     * @return Un objeto de tipo (Connection) Conexión
     */
    public Connection getConexion() {
        return this.objetoConexion;
    }

    /**
     * Método privado que crea una Conexión.
     * @return La Conexión (Connection)
     * @throws java.sql.SQLException Si existe algún error
     */
    private Connection Conexion() {
        try {
           Class.forName("org.postgresql.Driver").newInstance(); // Se registra el driver
           cadenaConexion = "jdbc:postgresql://" + nombreHost + "/"+ nombreBD; // Se crea la cadena de conexión
           //JOptionPane.showMessageDialog(null, cadenaConexion);
           return DriverManager.getConnection(cadenaConexion, usuario, clave);
         }
         catch (Exception ex){
              Mensajes.mError("Acción fallida: " + ex.getMessage(),"Error de logueo.");
              return null;
         }

    }
}
