/*
 * ProyectoBibliotecaApp1.java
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

import java.awt.Image;
import java.awt.Toolkit;
//import java.util.logging.Level;
//import java.util.logging.Logger;
//import javax.swing.UIManager;
//import javax.swing.UnsupportedLookAndFeelException;
import org.jdesktop.application.Application;
import org.jdesktop.application.SingleFrameApplication;

/**
 * The main class of the application.
 */
public class ProyectoBibliotecaApp extends SingleFrameApplication {

    /**
     * At startup create and show the main frame of the application.
     */
    @Override protected void startup() {
//    try {
//            UIManager.setLookAndFeel(new com.jtattoo.plaf.aluminium.AluminiumLookAndFeel());
//        } catch (UnsupportedLookAndFeelException ex) {
//            Logger.getLogger(ProyectoBibliotecaApp.class.getName()).log(Level.SEVERE, null, ex);
//        }
        show(new ProyectoBibliotecaView(this));
    }

    /**
     * This method is to initialize the specified window by injecting resources.
     * Windows shown in our application come fully initialized from the GUI
     * builder, so this additional configuration is not needed.
     */
    @Override protected void configureWindow(java.awt.Window root) {
        root.setIconImage(imageFromJar("imgs/proyectobiblioteca.png"));

    }

    public Image imageFromJar(String path){
		return Toolkit.getDefaultToolkit()
		.getImage(getClass().getClassLoader().getResource(path));
    }
    /**
     * A convenient static getter for the application instance.
     * @return the instance of ProyectoBibliotecaApp
     */
    public static ProyectoBibliotecaApp getApplication() {
        return Application.getInstance(ProyectoBibliotecaApp.class);
    }

    /**
     * Main method launching the application.
     */
    public static void main(String[] args) {

        launch(ProyectoBibliotecaApp.class, args);

    }
}
