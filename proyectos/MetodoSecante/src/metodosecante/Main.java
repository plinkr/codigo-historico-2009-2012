/*
 * Main.java
 * 
 * Copyright (C) 2010 Aliet Exposito <aliet.exposito at gmail.com>
 * 
 * This file is part of xkill.
 * 
 * xkill is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * xkill is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with xkill.  If not, see <http ://www.gnu.org/licenses/>.
 */
package metodosecante;

/**
 *
 * @author Aliet Exposito <aliet.exposito at gmail.com>
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
       System.out.println(SecantMethod(0, 1, 5E-17, 200));

    }

    static double f(double x) {
        return Math.cos(x) - x*x*x;
        }

    static double SecantMethod(double xn_1, double xn, double e, int m) {
        int n;
        double d;
        for (n = 1; n <= m; n++) {
            d = (xn - xn_1) / (f(xn) - f(xn_1)) * f(xn);
            if (Math.abs(d) < e) {
                return xn;
            }
            xn_1 = xn;
            xn = xn - d;
        }
        return xn;
    }

}
