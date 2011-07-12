/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author JIv
 */

import java.awt.Color;

public class Constantes {

               public static int FILAS_PIEZAS = 4;
	       public static int COLUMNAS_PIEZAS = 4;
	       public static int NUM_PIEZAS = 7;
               public static int NUM_ROTACIONES = 4;
	       public static int FILAS_PANTALLA = 21;
	       public static int COLUMNAS_PANTALLA = 13;
	       public static int ANCHO_CELDA = 20;
	       public static int ALTO_CELDA = 20;
               public static int NUM_LINEAS_POR_NIVEL = 1;

                    private static Color [] m_COLORES = {Color.RED, Color.BLUE, Color.ORANGE, Color.PINK, Color.CYAN, Color.MAGENTA, Color.YELLOW};

		    private static int [] m_NIVELES = {1000, 800, 640, 512, 410, 328, 262, 210, 168, 134};

		public static Color COLORES(int color)
		{
			return m_COLORES[color];
		}

		public static int NIVELES(int nivel)
		{
			return m_NIVELES[nivel];
		}

}
