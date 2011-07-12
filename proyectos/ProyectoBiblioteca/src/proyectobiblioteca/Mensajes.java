/*
 * Mensajes.java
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

import javax.swing.JOptionPane;
/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class Mensajes {

public static void mError(String mensaje, String titulo) {
    JOptionPane.showMessageDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(), mensaje, titulo, JOptionPane.ERROR_MESSAGE);
}
public static void mInfo(String mensaje, String titulo) {
    JOptionPane.showMessageDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(), mensaje, titulo, JOptionPane.INFORMATION_MESSAGE);
}
public static boolean mSiNo(String mensaje, String titulo) {
    if (JOptionPane.showConfirmDialog(ProyectoBibliotecaApp.getApplication().getMainFrame(), mensaje, titulo, JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE) == 0)
        return true;

    else return false;
}
}