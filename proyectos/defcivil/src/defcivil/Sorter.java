/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package defcivil;

/**
 *
 * @author under
 */

public class Sorter {

    static <T extends Comparable<? super T>> void qsortit(T[] array) {
        qsortit(array, 0, array.length - 1);
    }
    static <T extends Comparable<? super T>> void qsortit(T[] array, int izq0, int derecha0) {
        int izq, derecha;
        T pivote, temp;
        izq = izq0;
        derecha = derecha0 + 1;
        pivote = array[izq0];
        do {
            do izq++;
            while (izq <= derecha0 && array[izq].compareTo(pivote) < 0);
            do derecha--;
            while (array[derecha].compareTo(pivote) > 0);
            if (izq < derecha) {
                temp = array[izq];
                array[izq] = array[derecha];
                array[derecha] = temp;
            }
        }
        while (izq <= derecha);
        temp = array[izq0];
        array[izq0] = array[derecha];
        array[derecha] = temp;
        if (izq0 < derecha) qsortit(array, izq0, derecha);
        if (izq < derecha0) qsortit(array, izq, derecha0);
    }
//@Test
    public static int[] sortPeople(int argv[]) {
        int popOrden[] = new int[argv.length];
        Integer array[] = new Integer[argv.length];
        for (int i = 0; i < argv.length; i++)
            array[i] = argv[i];

        qsortit(array);

        for (int i=0 ; i < argv.length ; i++) {
            popOrden[i] = array[i] ;
            System.out.print(popOrden[i] + " ");

        }
        System.out.println("<--- Cantidad de personas en orden.");
        return popOrden;
    }
}