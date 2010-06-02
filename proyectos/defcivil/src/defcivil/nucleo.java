/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package defcivil;

/**
 *
 * @author under
 */
public class nucleo {
    private String address;
    private int menores,ancianos, adultos, qpunto;

    nucleo(String address, int menores, int ancianos, int adultos) {
        this.address = address;
        this.menores = menores;
        this.ancianos = ancianos;
        this.adultos = adultos;
    }

    public int getMenores() {
        return menores;
    }

    public int getAncianos() {
        return ancianos;
    }

    public int getPeople() {
        int people;
        people = menores + ancianos + adultos;
        return people;
    }

    public String getAddress() {
        return address;
    }

    public void setPunto(int qpunto) {
        this.qpunto = qpunto;
    }

    public int getPunto() {
        return qpunto;
    }

}
