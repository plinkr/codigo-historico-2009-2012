/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package defcivil;

/**
 *
 * @author under
 */
public class punto {

    public nucleo[] nucloids = new nucleo[200];
    private int peoples = 0, i = -1;

    public void annadirNucleo (nucleo nucleoid)  {
        i += 1;
        nucloids[i] = nucleoid;
    }

    public void cuentaPeople() {
        this.peoples = 0;
        for (int cont = 0; cont <= i ; cont++){
            this.peoples += nucloids[cont].getPeople();
        }
    }

    public int contCapacidad() {
        cuentaPeople();
        if (peoples < 200) {
            return (200-peoples);
        } else {
            return -1;
        }
    }

    public int getPeople() {
        cuentaPeople();
        return peoples;
    }

    public int getPosNucloids() {
        return i;
    }
    public int getNucloids() {
        return i+1;
    }
}
