/*
 * GameOfLife.java
 * 
 * Copyright (C) 2010 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of Game of Life.
 * 
 * Game of Life is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * Game of Life is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with Game of Life.  If not, see <http ://www.gnu.org/licenses/>.
 */

package gameoflife;

import java.awt.*;
//import java.util.Random;


/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class GameOfLife {


    static void fillGrid(Graphics g, boolean grid[][]) {
            
         for (int i = 0; i < 101; i++) {
               for (int j = 0; j < 101; j++) {
 
                  if (grid[i][j] == true){
                      g.setColor(Color.BLACK);
                      
                  }
                  else {
                      g.setColor(Color.WHITE);
                  }
                  g.fillRect(i*5, (j+4)*5, 5, 5);
               
               }
         }
    g.setColor(Color.LIGHT_GRAY);
    for (int x = 0;x <= 500; x+=5)
        for (int y = 0; y <= 525; y+=5) {
            g.drawRect(x, y, 5, 5);
    }

    }
   
    public static void main(String[] args) throws InterruptedException  {

        Frame f = new Frame();
        f.setSize(505,530);
        f.setTitle("Game Of Life - Automata celular en 5 minutos...");
        f.setVisible(true);
        f.setResizable(false);
        f.setBackground(Color.WHITE);
        Graphics g = f.getGraphics();

       boolean grid[][] = new boolean[101][101];
       boolean vivas = true;
       int cantPop = 0,generacion = 0;
//       Random rand = new Random();

       for (int i = 0; i < 100; i++) {
           for (int j = 0; j < 100; j++) {
               if (Math.random() < 0.25) {
                   grid[i][j] = true;
//                   if (rand.nextInt(3) == 1 && i != 100 && j != 100) grid[i+1][j+1] = true;
               }
               else grid[i][j] = false;
           }
       }

       boolean gridtemp[][] = new boolean[101][101];

       fillGrid(g, grid);

       grid[60][40] = true;
       grid[60][41] = true;
       grid[60][42] = true;
       grid[61][42] = true;
       grid[62][41] = true;


       while (vivas) {
           cantPop = 0;
           for (int i = 1; i < 100; i++) {
               for (int j = 1; j < 100; j++) {
                   boolean cell[][] = {
                         {grid[i-1][j-1],grid[i-1][j],grid[i-1][j+1]},
                         {grid[i][j-1],grid[i][j],grid[i][j+1]},
                         {grid[i+1][j-1],grid[i+1][j],grid[i+1][j+1]}
                     };
                   if (grid[i][j] == true) {
                      cantPop++;
                     if (vive(cell)) {
                      gridtemp[i][j] = true;
                     } else gridtemp[i][j] = false;
                   } else {
                       gridtemp[i][j] = nace(cell);
                   }
                }
           }

           if (cantPop == 0 ) {
               System.out.println("Todas las celulas estan muertas!");
               vivas = false;
               System.exit(1);
           }

           
           generacion++;
            for (int i = 0; i < 100; i++) {
               for (int j = 0; j < 100; j++) {
                   grid[i][j] = gridtemp[i][j];

               }

            }


           fillGrid(g, grid);
//           Thread.sleep(250);
           if (generacion == 300 ) vivas = false;

       }
       System.out.println(generacion+" "+cantPop);
       System.exit(0);
    }

    static boolean vive(boolean cell[][]) {

        int cont = -1;

            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++) {
                    if (cell[i][j] == true )
                        cont++;
                }
            if (cont == 2 || cont == 3)
                return true;

        return false;
    }

    static boolean nace(boolean cell[][]) {

        int cont = 0;

            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++) {
                    if (cell[i][j] == true)
                        cont++;
                }
            if (cont == 3)
                return true;

        return false;
    }



}
