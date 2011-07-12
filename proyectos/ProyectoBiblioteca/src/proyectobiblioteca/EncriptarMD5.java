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

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class EncriptarMD5 {

    public static String encriptarMD5(char[] passwordchar)
        {
        String password = convertChar2String(passwordchar);

           char[] HEXADECIMAL = { '0', '1', '2', '3', '4', '5', '6', '7', '8',
                                  '9', 'a', 'b', 'c', 'd', 'e', 'f' };
           MessageDigest md;
        try {
            md = MessageDigest.getInstance("MD5");


           byte[] bytes = md.digest(password.getBytes());
           StringBuilder sb = new StringBuilder(2 * bytes.length);
           for (int i = 0; i < bytes.length; i++)
           {
              int low = (int)(bytes[i] & 0x0f);
              int high = (int)((bytes[i] & 0xf0) >> 4);
              sb.append(HEXADECIMAL[high]);
              sb.append(HEXADECIMAL[low]);
           }
           password=sb.toString();
           return password;
                   } catch (NoSuchAlgorithmException ex) {
            return null;
        }

        }
    
    public static String convertChar2String(char[] passwordchar) {
        String password = "";
        for (int i = 0; i < passwordchar.length; i++)
            password = password + passwordchar[i];
        return password;
    }
}
