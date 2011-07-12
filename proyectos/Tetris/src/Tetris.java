
import java.util.Random;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author JIv
 */
public class Tetris {
                private Pieza [] m_matrizPiezas;
		private MatrizPantalla m_matrizPantalla;
		private Pieza m_piezaActual;
		private Pieza m_piezaSiguiente;
		private boolean m_juegoTerminado = false;
		private int m_puntuacion;
		private int m_nivel;
		private int m_numLineas;
		private Random r;


		public Tetris() throws Exception
		{
			m_matrizPantalla = new MatrizPantalla();
			m_matrizPiezas = new Pieza[Constantes.NUM_PIEZAS];
			String formaPieza1 = "";
			String formaPieza2 = "";
			String formaPieza3 = "";
			String formaPieza4 = "";

            //          **
            //  Pieza   **
            // Observacion: Esa Pieza no Rota
            formaPieza1 += "1100";
            formaPieza1 += "1100";
            formaPieza1 += "0000";
            formaPieza1 += "0000";

			m_matrizPiezas[0] = new Pieza(formaPieza1, formaPieza1, formaPieza1, formaPieza1, 7);

            //
            //  Pieza   ****
            // Observacion: Esa Pieza solo tiene 2 posiciones
            formaPieza2 = "";
            formaPieza2 += "1000";
            formaPieza2 += "1000";
            formaPieza2 += "1000";
            formaPieza2 += "1000";

	    formaPieza1 = "";
            formaPieza1 += "0000";
            formaPieza1 += "1111";
            formaPieza1 += "0000";
            formaPieza1 += "0000";

			m_matrizPiezas[1] = new Pieza(formaPieza1, formaPieza2, formaPieza1, formaPieza2, 1);

            //          *
            //  Pieza   ***
            formaPieza1 = "";
            formaPieza1 += "1100";
            formaPieza1 += "1000";
            formaPieza1 += "1000";
            formaPieza1 += "0000";

            formaPieza2 = "";
            formaPieza2 += "1110";
            formaPieza2 += "0010";
            formaPieza2 += "0000";
            formaPieza2 += "0000";

            formaPieza3 = "";
            formaPieza3 += "0100";
            formaPieza3 += "0100";
            formaPieza3 += "1100";
            formaPieza3 += "0000";

            formaPieza4 = "";
            formaPieza4 += "1000";
            formaPieza4 += "1110";
            formaPieza4 += "0000";
            formaPieza4 += "0000";
            m_matrizPiezas[2] = new Pieza(formaPieza1, formaPieza2, formaPieza3, formaPieza4, 2);

            //           *
            //  Pieza   ***
            formaPieza1 = "";
            formaPieza1 += "1000";
            formaPieza1 += "1100";
            formaPieza1 += "1000";
            formaPieza1 += "0000";

            formaPieza2 = "";
            formaPieza2 += "1110";
            formaPieza2 += "0100";
            formaPieza2 += "0000";
            formaPieza2 += "0000";

            formaPieza3 = "";
            formaPieza3 += "0100";
            formaPieza3 += "1100";
            formaPieza3 += "0100";
            formaPieza3 += "0000";

            formaPieza4 = "";
            formaPieza4 += "0100";
            formaPieza4 += "1110";
            formaPieza4 += "0000";
            formaPieza4 += "0000";
            m_matrizPiezas[3] = new Pieza(formaPieza1, formaPieza2, formaPieza3, formaPieza4, 3);

            //           **
            //  Pieza   **
            // Observacion: Esa formaPieza solo tiene 2 posiciones
            formaPieza1 = "";
            formaPieza1 += "0110";
            formaPieza1 += "1100";
            formaPieza1 += "0000";
            formaPieza1 += "0000";

            formaPieza2 = "";
            formaPieza2 += "1000";
            formaPieza2 += "1100";
            formaPieza2 += "0100";
            formaPieza2 += "0000";
			m_matrizPiezas[4] = new Pieza(formaPieza1, formaPieza2, formaPieza1, formaPieza2, 4);

            //         **
            //  Pieza   **
            // Observacion: Esa formaPieza solo tiene 2 posiciones
            formaPieza1 = "";
            formaPieza1 += "1100";
            formaPieza1 += "0110";
            formaPieza1 += "0000";
            formaPieza1 += "0000";

            formaPieza2 = "";
            formaPieza2 += "0100";
            formaPieza2 += "1100";
            formaPieza2 += "1000";
            formaPieza2 += "0000";

			m_matrizPiezas[5] = new Pieza(formaPieza1, formaPieza2, formaPieza1, formaPieza2, 5);

            //            *
            //  Pieza   ***
            formaPieza1 = "";
            formaPieza1 += "1100";
            formaPieza1 += "0100";
            formaPieza1 += "0100";
            formaPieza1 += "0000";

	    formaPieza2 = "";
            formaPieza2 += "1110";
            formaPieza2 += "1000";
            formaPieza2 += "0000";
            formaPieza2 += "0000";

            formaPieza3 = "";
            formaPieza3 += "1000";
            formaPieza3 += "1000";
            formaPieza3 += "1100";
            formaPieza3 += "0000";

            formaPieza4 = "";
            formaPieza4 += "0010";
            formaPieza4 += "1110";
            formaPieza4 += "0000";
            formaPieza4 += "0000";
            m_matrizPiezas[6] = new Pieza(formaPieza1, formaPieza2, formaPieza3, formaPieza4, 6);

			r = new Random();
			nuevoJuego();
//			m_juegoTerminado = true;


		}



		public int [][]matrizPantalla()
		{
				return m_matrizPantalla.GetMatrizPantalla();

		}

		public boolean juegoTerminado()
		{
				return m_juegoTerminado;

		}

		public Pieza piezaSiguiente()
		{
				return m_piezaSiguiente;

		}

		public int puntuacion()
		{
				return m_puntuacion;

		}

		public int numLineas()
		{
				return m_numLineas;

		}

		public int nivel()
		{
				return m_nivel;

		}

		private Pieza nuevaPieza()
		{
			int proxRand = r.nextInt(Constantes.NUM_PIEZAS);
			Pieza p = m_matrizPiezas[proxRand].Clone();
//                        if (proxRand == 1) {
//                            return p.formas[1];
//                        } else
			return p;
		}

		public void muevePiezaAbajo() throws Exception
		{
			int numLineasHechas;
			Pieza pTemp = m_piezaActual.Clone();
			m_matrizPantalla.borrarPieza(m_piezaActual);
			pTemp.SetPosY(pTemp.GetPosY() + 1);
			if (m_matrizPantalla.puedeBajarPieza(pTemp))
			{
				m_piezaActual = pTemp;
			}
			else
			{
				m_matrizPantalla.pintarPieza(m_piezaActual);
				m_piezaActual = m_piezaSiguiente;
				if (!m_matrizPantalla.puedeBajarPieza(m_piezaActual) && m_piezaActual.GetPosY() < 0)
				{
					m_juegoTerminado = true;
				}
				m_piezaSiguiente = nuevaPieza();
				m_puntuacion += 4;
				numLineasHechas = compruebaLineasCompletas();
				if (numLineasHechas > 0)
					m_puntuacion += calculaPuntuacion(numLineasHechas);
				m_numLineas += numLineasHechas;

			}
			if (!m_juegoTerminado)
				m_matrizPantalla.pintarPieza(m_piezaActual);
		}

		public void muevePiezaDerecha() throws Exception
		{
			Pieza pTemp = m_piezaActual.Clone();
			m_matrizPantalla.borrarPieza(m_piezaActual);
			pTemp.SetPosX(pTemp.GetPosX() + 1);
			if (m_matrizPantalla.puedeMoverPieza(pTemp))
			{
				m_piezaActual = pTemp;
			}
			m_matrizPantalla.pintarPieza(m_piezaActual);
		}

		public void muevePiezaIzquierda() throws Exception
		{
			Pieza pTemp = m_piezaActual.Clone();
			m_matrizPantalla.borrarPieza(m_piezaActual);
			pTemp.SetPosX(pTemp.GetPosX() - 1);
			if (m_matrizPantalla.puedeMoverPieza(pTemp))
			{
				m_piezaActual = pTemp;
			}
			m_matrizPantalla.pintarPieza(m_piezaActual);
		}

		public void rotaPiezaIzquierda() throws Exception
		{
			Pieza pTemp = m_piezaActual.Clone();
			m_matrizPantalla.borrarPieza(m_piezaActual);
			pTemp.rotarIzquierda();
			if (m_matrizPantalla.puedeMoverPieza(pTemp))
			{
				m_piezaActual = pTemp;
			}
			m_matrizPantalla.pintarPieza(m_piezaActual);
		}

		public void rotaPiezaDerecha() throws Exception
		{
			Pieza pTemp = m_piezaActual.Clone();
			m_matrizPantalla.borrarPieza(m_piezaActual);
			pTemp.rotarDerecha();
			if (m_matrizPantalla.puedeMoverPieza(pTemp))
			{
				m_piezaActual = pTemp;
			}
			m_matrizPantalla.pintarPieza(m_piezaActual);
		}

		public void nuevoJuego() throws Exception
		{
			m_puntuacion = 0;
			m_numLineas = 0;
			m_nivel = 0;
			inicializa();
		}

		public void nuevoNivel() throws Exception
		{
			if (m_nivel < 9)
				m_nivel++;
			m_numLineas = 0;
			inicializa();
		}

		public void inicializa() throws Exception
		{
			m_matrizPantalla.borrarPantalla();
			m_piezaActual = nuevaPieza();
//			Thread.sleep(100); // Retardo para que no salgan las dos primeras piezas iguales
			m_piezaSiguiente = nuevaPieza();
			m_matrizPantalla.pintarPieza(m_piezaActual);
			m_juegoTerminado = false;
		}

		private int compruebaLineasCompletas() throws Exception
		{
			return m_matrizPantalla.eliminaLineasCompletas();
		}

                
		private int calculaPuntuacion(int numLineasHechas)
		{
			int puntuacion = 0;
			switch (numLineasHechas)
			{
                                case 4:
					puntuacion += 4 * 13 * (m_nivel + 1) * 2;
				case 3:
					puntuacion += 3 * 13 * (m_nivel + 1) * 2;
				case 2:
					puntuacion += 2 * 13 * (m_nivel + 1) * 2;
				case 1:
					puntuacion += 13 * (m_nivel + 1) * 2;
//					break;
			}
                  
                 
			return puntuacion;
		}

}
