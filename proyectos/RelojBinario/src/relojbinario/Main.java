/*
 * Main.java
 * 
 * Copyright (C) 2011 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "RelojBinario".
 * 
 * "RelojBinario" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "RelojBinario" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "RelojBinario".  If not, see <http ://www.gnu.org/licenses/>.
 */

package relojbinario;

import java.util.Calendar;

/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException {
        // TODO code application logic here
        
        int[][] relojBin = new int[6][4];
        String hora, minutos, segundos;
        Calendar rightnow;
        char[] horaConcatenada = new char[10];
        Runtime runtime = Runtime.getRuntime();

        boolean loop = false;

        loop = args.length == 0 ? false : args[0].equals("loop");
        do {
//            Console konsol = System.console();
        rightnow = Calendar.getInstance();
        hora = String.format("%02d", rightnow.get(Calendar.HOUR_OF_DAY));
        minutos = String.format("%02d", rightnow.get(Calendar.MINUTE));
        segundos = String.format("%02d", rightnow.get(Calendar.SECOND));
        horaConcatenada = (hora + minutos + segundos).toCharArray();


        System.out.println(hora+":"+minutos+":"+segundos);

        for (int i = 0; i < 6; i++) {
        relojBin[i][0] = 0;
    	relojBin[i][1] = 0;
    	relojBin[i][2] = 0;
    	relojBin[i][3] = 0;
        switch(horaConcatenada[i]) {
    	    case '1':
                relojBin[i][3] = 1;
                break;
    	    case '2':
                relojBin[i][2] = 1;
                break;
    	    case '3':
                relojBin[i][3] = 1;
                relojBin[i][2] = 1;
                break;
    	    case '4':
                relojBin[i][1] = 1;
                break;
    	    case '5':
                relojBin[i][3] = 1;
                relojBin[i][1] = 1;
                break;
	        case'6':
                relojBin[i][2] = 1;
                relojBin[i][1] = 1;
                break;
            case '7':
                relojBin[i][3] = 1;
                relojBin[i][2] = 1;
                relojBin[i][1] = 1;
                break;
    	    case '8':
                relojBin[i][0] = 1;
                break;
    	    case '9':
                relojBin[i][3] = 1;
                relojBin[i][0] = 1;
                break;
    	    }

        }
        
            for (int i = 0; i <= 3; i++) {
        for (int j=0; j <= 5; j++){
            if (relojBin[j][i] == 1) {
                   
                    System.out.print("1 ");
//                konsol.printf("%s ","1"); // corriendo desde netbeans da bateo,
                }
                else {
//                konsol.printf("%d ","0"); //no tiene Console a donde escribir...
                    System.out.print("0 ");
                }
            
        }
                System.out.println("");
    }
        Thread.sleep(1000);
    } while (loop);
    }

}
