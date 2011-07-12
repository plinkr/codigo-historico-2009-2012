/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author JIv
 */
public class MatrizPantalla {
    int [][] m_matrizPantalla;

		public MatrizPantalla()
		{
			m_matrizPantalla = new int[Constantes.FILAS_PANTALLA][ Constantes.COLUMNAS_PANTALLA];
		}

		public int [][] GetMatrizPantalla()
		{
				return m_matrizPantalla;
		}

                

		public int GetMatrizPantalla(int y, int x) throws Exception
		{

				if (x < 0 || x > Constantes.COLUMNAS_PANTALLA || y < 0 || y > Constantes.FILAS_PANTALLA)
					throw new Exception("El intervalo está fuera del índice");
				else
					return m_matrizPantalla[y][x];
                 }

                public void SetMatrizPantalla(int y, int x, int value) throws Exception
                    {
				if (!(x < 0 || x > Constantes.COLUMNAS_PANTALLA || y < 0 || y > Constantes.FILAS_PANTALLA))
					m_matrizPantalla[y][x] = value;
				else
					throw new Exception("El intervalo está fuera del índice");

                    }

		public void pintarPieza(Pieza p) throws Exception
		{
			int ancho = p.getAncho();
			int alto = p.getAlto();

			for (int x = 0; x < ancho; x++)
			{
				for (int y = 0; y < alto; y++)
				{
					if (p.GetFormas(y, x) == 1 && p.GetPosY() + y >= 0)
					{
					    m_matrizPantalla[p.GetPosY() + y][ p.GetPosX() + x] = p.GetColor();
                                            //SetMatrizPantalla(p.GetPosY() + y, p.GetPosX() + x, p.GetColor());
					}
				}
			}
		}

		public boolean puedeBajarPieza(Pieza p) throws Exception
		{
			boolean puede = true;
			int ancho = p.getAncho();
			int alto = p.getAlto();
			if (p.GetPosY() + p.getAlto() > Constantes.FILAS_PANTALLA || hayColision(p))
			{
				puede = false;
			}
			return puede;
		}

		public boolean hayColision(Pieza p) throws Exception
		{
			boolean hay = false;
			int ancho = p.getAncho();
			int alto = p.getAlto();
			for (int x = 0; x < ancho; x++)
			{
				for (int y = 0; y < alto; y++)
				{
					if (p.GetFormas(y, x) == 1 && p.GetPosY() + y >= 0)
					{
						if (m_matrizPantalla[p.GetPosY() + y][ p.GetPosX() + x] != 0)
						//if (GetMatrizPantalla(p.GetPosY() + y, p.GetPosX() + x) != 0)
                                                {
							hay = true;
						}
					}
				}
			}
			return hay;
		}

		public boolean puedeMoverPieza(Pieza p) throws Exception
		{
			boolean puede = true;
			int ancho = p.getAncho();
			int alto = p.getAlto();
			if (p.GetPosX() < 0 || p.GetPosX() + p.getAncho() > Constantes.COLUMNAS_PANTALLA || hayColision(p))
			{
				puede = false;
			}
			return puede;
		}

		public void borrarPieza(Pieza p) throws Exception
		{
			int ancho = p.getAncho();
			int alto = p.getAlto();
			for (int x = 0; x < ancho; x++)
			{
				for (int y = 0; y < alto; y++)
				{
					if (p.GetFormas(y, x) == 1 && p.GetPosY() + y >= 0)
					{
						m_matrizPantalla[p.GetPosY() + y][ p.GetPosX() + x] = 0;
                                            //SetMatrizPantalla(p.GetPosY() + y, p.GetPosX() + x, 0);
					}
				}
			}
		}

		public void borrarPantalla()
		{
			m_matrizPantalla = new int[Constantes.FILAS_PANTALLA][ Constantes.COLUMNAS_PANTALLA];
		}

		public int eliminaLineasCompletas() throws Exception
		{
			boolean filaCompleta = true;
			int numFilasCompletas = 0;
			int x;
			for (int y = 0; y < Constantes.FILAS_PANTALLA; y++)
			{
				filaCompleta = true;
				x = 0;
				while (x < Constantes.COLUMNAS_PANTALLA && filaCompleta)
				{
					if (m_matrizPantalla[y][x] == 0)
                                    //if (GetMatrizPantalla(y, x) == 0)
					{
						filaCompleta = false;
					}
					x++;
				}
				if (filaCompleta)
				{
					eliminaLinea(y);
					numFilasCompletas++;
				}
			}
			return numFilasCompletas;
		}

		private void eliminaLinea(int linea) throws Exception
		{
			for (int y = linea; y > 0; y--)
			{
				for (int x = 0; x < Constantes.COLUMNAS_PANTALLA; x++)
				{
				     m_matrizPantalla[y][x] = m_matrizPantalla[y - 1][x];
                                    //SetMatrizPantalla(y, x, GetMatrizPantalla(y - 1, x));
				}
			}
		}

}
