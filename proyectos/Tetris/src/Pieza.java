/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author JIv
 */
public class Pieza  {

                private int m_posX, m_posY;
                private int m_color;
		private int m_rotacion;
		private FormaPieza [] formas = new FormaPieza[Constantes.NUM_ROTACIONES];

		public Pieza()
		{

		}

		public Pieza(String formaPiezaRotacion1, String formaPiezaRotacion2, String formaPiezaRotacion3, String formaPiezaRotacion4, int color) throws Exception
		{
			m_color = color;
			m_rotacion = 0;
			formas[0] = new FormaPieza(formaPiezaRotacion1);
			formas[1] = new FormaPieza(formaPiezaRotacion2);
			formas[2] = new FormaPieza(formaPiezaRotacion3);
			formas[3] = new FormaPieza(formaPiezaRotacion4);
			m_posX = 6;
			m_posY = 0 - getAlto() + 1;
		}

                public int GetFormas(int y, int x) throws Exception
		{
			
				if (x < 0 || x > Constantes.COLUMNAS_PIEZAS || y < 0 || y > Constantes.FILAS_PIEZAS)
					throw new Exception("El intervalo está fuera del índice");
				else
                                {

                                      return ((FormaPieza)formas[m_rotacion]).GetMatrizPieza(y, x);
                                }
			}

                public void SetFormas(int y, int x, int value) throws Exception
                {

				if (!(x < 0 || x > Constantes.COLUMNAS_PIEZAS || y < 0 || y > Constantes.FILAS_PIEZAS))
					((FormaPieza)formas[m_rotacion]).SetMatrizPieza(y, x, value);
				else
					throw new Exception("El intervalo está fuera del índice");
                }
			
		

		public int getAncho()
		{
				return ((FormaPieza)formas[m_rotacion]).GetAncho();
			
		}

		public int getAlto()
		{
				return ((FormaPieza)formas[m_rotacion]).GetAlto();
		}

		public int GetPosX()
		{
				return m_posX;
                }

                public void SetPosX(int value)
                {
				m_posX = value;		
		}

		public int GetPosY()
		{
				return m_posY;
                }

                public void SetPosY(int value)
                {
				m_posY = value;
			
		}

		public int GetColor()
		{
				return m_color;
                }


                public void SetColor(int value)
                {
				m_color = value;
		
		}

		public void rotarDerecha()
		{
			if (m_rotacion < Constantes.NUM_ROTACIONES - 1)
				m_rotacion++;
			else
				m_rotacion = 0;
		}

		public void rotarIzquierda()
		{
			if (m_rotacion > 0)
				m_rotacion--;
			else
				m_rotacion = Constantes.NUM_ROTACIONES - 1;
		}

                public Pieza Clone()
		{
			Pieza p = new Pieza();
//			p.formas = (FormaPieza[])this.formas.clone();
                        System.arraycopy(this.formas, 0, p.formas, 0, this.formas.length);
                        p.m_posY = this.GetPosY();
			p.m_posX = this.GetPosX();
			p.m_color = this.GetColor();
			p.m_rotacion = this.m_rotacion;
			return p;
		}

}
