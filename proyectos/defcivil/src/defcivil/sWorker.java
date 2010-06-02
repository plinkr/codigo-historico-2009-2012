/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package defcivil;

/**
 *
 * @author under
 */

public class sWorker  {
    private punto puntos[] = new punto[3];
    private int totalnucleoids = 0;


    sWorker(punto[] puntos) {
        this.puntos = puntos;
        this.calcTotalnucleoids();
    }
    private void calcTotalnucleoids() {
        int cuantosnucleoids = 0;
        try {
            for (int cont = 0; cont < puntos.length; cont++) {
                cuantosnucleoids = puntos[cont].getNucloids();
//            System.out.println("Los puntos tienen "+cuantosnucleoids+" nucleos respectivamente.");
                totalnucleoids += cuantosnucleoids;
            }
        } catch (NullPointerException e) {
            //  continue;
        }
    }

    public int getEvacuados() {
        int cuantosnucleoids = 0;
        int cantidadevac =0;

        for (int cont = 0; cont < puntos.length; cont++) {
            try {
                cuantosnucleoids = puntos[cont].getPosNucloids();
                int localcantidadevac = 0;
                for (int j = 0 ; j <= cuantosnucleoids; j++) {
                    localcantidadevac += puntos[cont].nucloids[j].getPeople();
                    System.out.println("En el nucleo \""+puntos[cont].nucloids[j].getAddress()+"\" de el Punto "
                                       +(cont+1)+ " hay un total de "+puntos[cont].nucloids[j].getPeople()+" personas.");
                }
                System.out.println("En el Punto de evacuacion "+(cont+1)+ " hay "+localcantidadevac+" evacuados.");
                System.out.println("----------------------------------------------------------------------");
                mainFrameApp.addResultados("En el Punto de evacuacion "+(cont+1)+ " hay "+localcantidadevac+" evacuados.");
                cantidadevac += localcantidadevac;
            } catch (NullPointerException e) {
                //continue;
            }
        }
        System.out.println("La cantidad de evacuados total es: " + cantidadevac);
        System.out.println("----------------------------------------------------------------------");

        mainFrameApp.addResultados("La cantidad de evacuados total es: "+cantidadevac);
        mainFrameApp.addResultados("----------------------------------------------------------------------");
        return cantidadevac;
    }

    public int getPromAncianos() {
        int cuantosnucleoids = 0;
        int promancianos =0;

        for (int cont = 0; cont < puntos.length; cont++) {
            try {
                cuantosnucleoids = puntos[cont].getPosNucloids();
                for (int j = 0 ; j <= cuantosnucleoids; j++) {
                    promancianos += puntos[cont].nucloids[j].getAncianos();
                }
            } catch (NullPointerException e) {
                // continue;
            }
        }
        return (promancianos/totalnucleoids);
    }

    public void mayorMenor() {
        int cuantosnucleoids = 0,  jj = 0;
//    int promenores[] = new int[totalnucleoids];
//    String addrpromenores[] =new String[totalnucleoids];
        int promenores = 0;
        String addrpromenores = "";

        for (int cont = 0; cont < puntos.length; cont++) {
            try {
                cuantosnucleoids = puntos[cont].getPosNucloids();
                for (int j = 0 ; j <= cuantosnucleoids; j++) {
                    if (promenores <= puntos[cont].nucloids[j].getMenores()) {
                        promenores = puntos[cont].nucloids[j].getMenores();
//                   try {
//                   promenores[jj] = lastpromenores;
//                   } catch (ArrayIndexOutOfBoundsException e) {
//                       System.out.println("totalnucleoids"+totalnucleoids);
//                   }
                        addrpromenores = puntos[cont].nucloids[j].getAddress();
                        //                jj += 1;
                    }
                }
            } catch (NullPointerException e) {
                //continue;
            }
        }
        mainFrameApp.addResultados("El nucleo con mayor cantidad de menores es: \""+addrpromenores+
                                   "\"\n con "+promenores+" menores de edad.");
        mainFrameApp.addResultados("----------------------------------------------------------------------");
        System.out.println("El nucleo con mayor cantidad de menores es: \""+addrpromenores+
                           "\" con "+promenores+" menores de edad." );
    }

    public void sortPeople() {
        int jj = 0, cuantosnucleoids = 0;
        int peopleList[] = new int[totalnucleoids];
        String orderAddress[] =new String[totalnucleoids];
        mainFrameApp.addResultados("---> La cantidad total de nucleos es "+totalnucleoids);
        for (int cont = 0; cont < puntos.length; cont++) {
            try {
                cuantosnucleoids = puntos[cont].getPosNucloids();
                for (int j = 0 ; j <= cuantosnucleoids; j++) {
                    peopleList[jj] = puntos[cont].nucloids[j].getPeople();
                    orderAddress[jj] = puntos[cont].nucloids[j].getAddress();
                    jj +=1;
                }
            } catch (NullPointerException e) {
                //continue;
            }
        }

        int orderPeople[] = Sorter.sortPeople(peopleList);
        int i =0, pos = 1;
        jj = 0;
        while (i < orderPeople.length) {
            for (int cunt=0 ; cunt < orderPeople.length ; cunt++) {
                if (peopleList[jj]  == orderPeople[i]) {
                    if (i >0) {
                        if (orderPeople[i] == orderPeople[i-1]) {
                            for (int cint = (pos+jj); cint < orderPeople.length; cint++) {
                                if (peopleList[cint]  == orderPeople[i]) {
                                    pos++;
                                    mainFrameApp.addResultados("El nucleo con direccion \""+orderAddress[cint]+"\" tiene "+peopleList[jj]+ " personas.");
                                    System.out.println("El nucleo con direccion \""+orderAddress[cint]+"\" tiene "+peopleList[jj]+ " personas.");
                                }
                            }
                        } else {
                            mainFrameApp.addResultados("El nucleo con direccion \""+orderAddress[jj]+"\" tiene "+peopleList[jj]+ " personas.");
                            System.out.println("El nucleo con direccion \""+orderAddress[jj]+"\" tiene "+peopleList[jj]+ " personas.");
                        }
                    } else {
                        mainFrameApp.addResultados("El nucleo con direccion \""+orderAddress[jj]+"\" tiene "+peopleList[jj]+ " personas.");
                        System.out.println("El nucleo con direccion \""+orderAddress[jj]+"\" tiene "+peopleList[jj]+ " personas.");
                    }
                    i++;
                    jj =0;
                    break;
                }
                jj++;
            }

        }

    }
}
