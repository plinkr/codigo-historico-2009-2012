/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package defcivil;

/**
 *
 * @author under
 */
import java.io.*;

public class EntradaSalida {

    private nucleo nucleoid;
    private punto puntos[] = new punto[3];
    private int  qpunto = 0;
    private sWorker sworker;

    EntradaSalida() {
        puntos[qpunto] = new punto();
    }

    public void AddIOdata(String address,int menores,int ancianos,int adultos) {

        if (menores+ancianos+adultos <= 200) {

            if  ((puntos[qpunto].contCapacidad() != -1)  &&
                    (puntos[qpunto].contCapacidad() >= menores+ancianos+adultos)) {
                nucleoid = new nucleo(address,menores,ancianos,adultos);
                puntos[qpunto].annadirNucleo(nucleoid);
            }  else if (qpunto < 2) {
                qpunto += 1;
                puntos[qpunto] = new punto();
                nucleoid = new nucleo(address,menores,ancianos,adultos);
                puntos[qpunto].annadirNucleo(nucleoid);
            } else {
                System.out.println("La capacidad se agoto en los puntos de evacuacion!");
                mainFrameApp.addResultados("La capacidad se agoto en los puntos de evacuacion!\n");
            }
        } else {
            mainFrameApp.addResultados("ERROR: La cantidad de personas en el nucleo" +
                                       " no deben exceder la capacidad del punto.\n" +
                                       "La cantidad total, "+(menores+ancianos+adultos)+ " es mayor que 200.\n----------------------------------------------------------------------");
            System.out.println("ERROR: La cantidad de personas en el nucleo" +
                               " no deben exceder la capacidad del punto.\n" +
                               "La cantidad total, "+(menores+ancianos+adultos)+ " es mayor que 200.");

        }
    }


    public void DefResults() {
        sworker = new sWorker(puntos);
        sworker.getEvacuados();
        mainFrameApp.addResultados("El promedio de ancianos por nucleo es de: " +
                                   sworker.getPromAncianos());
        mainFrameApp.addResultados("----------------------------------------------------------------------");
        System.out.println("El promedio de ancianos por nucleo es de: " +
                           sworker.getPromAncianos());
        System.out.println("----------------------------------------------------------------------");
        sworker.mayorMenor();
        System.out.println("----------------------------------------------------------------------");
        sworker.sortPeople();

    }
}
