/*
 * Fisica.java
 * 
 * Copyright (C) 2010 Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 * 
 * This file is part of "Lab Fisica".
 * 
 * "Lab Fisica" is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 * 
 * "Lab Fisica" is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 * 
 * You should have received a copy of the GNU General Public License
 * along with "Lab Fisica".  If not, see <http ://www.gnu.org/licenses/>.
 */

package proyectilresistenciaaire;


/**
 *
 * @author Aliet Exposito <aliet.exposito [at] gmail [dot] com>
 */
public class Fisica {

    private final float D,ro,A,C,masa,radio; //constantes: Arrastre del aire, Densidad del aire, Area de la silueta, Coeficiente de arrastre
    private float coordX,coordY,velocX,velocY,velocProyectil; //coordenadas X,Y, Velocidad en X,Velocidad en Y y Velocidad del Proyectil
    private float accelX,accelY; //aceleraciones en X Y
    private float tiempo;
    private final float deltaT;//variacion del tiempo en cada intervalo
    private final int n; //numero maximo de intervalos
    private final float pi = 3.141592653589793f, g  = 9.80665f;

        public Fisica(float densidadAire,float coeficienteArrastre,float masaCuerpo,float radioCuerpo,
                float coordenadaX,float coordenadaY,float velocidadX,float velocidadY,
                float tiempoInicial,float variacionTiempo,int intervalos,float velocidad,float angulo) {
            ro     = densidadAire;
            C      = coeficienteArrastre;
            masa   = masaCuerpo;
            radio  = radioCuerpo;
            coordX = coordenadaX;
            coordY = coordenadaY;
            tiempo = tiempoInicial;
            deltaT = variacionTiempo;
            n      = intervalos;

            if (velocidadX == 0.0f && velocidadY == 0.0f && velocidad != 0.0f && angulo != 0.0f) {
                velocX = (float)(velocidad*(Math.cos(Math.toRadians(angulo))));
                velocY = (float)(velocidad*(Math.sin(Math.toRadians(angulo))));
                velocProyectil = velocidad;

            } else {
                velocX = velocidadX;
                velocY = velocidadY;
                velocProyectil = (float)Math.sqrt(velocX*velocX+velocY*velocY);
            }

            A = pi*(radio*radio);
            D = ro*C*A/2;
        }



        public float[][] calculaIteracion() {
            float[][] results = new float[n][7];
            for (int i = 0; i < n /*&& tiempo < n*deltaT*/; i++) {
                accelX = -((D/masa)*velocProyectil*velocX);
                accelY = -g-((D/masa)*velocProyectil*velocY);
                results[i][0] = coordX;
                results[i][1] = coordY;
                results[i][2] = velocX;
                results[i][3] = velocY;
                results[i][4] = accelX;
                results[i][5] = accelY;
                results[i][6] = i*deltaT;
                velocX = results[i][2]+accelX*deltaT;
                velocY = results[i][3]+accelY*deltaT;
                coordX = results[i][0]+velocX*deltaT+0.5f*accelX*(deltaT*deltaT);
                coordY = results[i][1]+velocY*deltaT+0.5f*accelY*(deltaT*deltaT);
                velocProyectil = (float)Math.sqrt(velocX*velocX+velocY*velocY);

                tiempo += deltaT;
                
                if (coordY <= 0) break;
            }

            return results;
        }

        public float getTiempo() {
            return tiempo;
        }
}
