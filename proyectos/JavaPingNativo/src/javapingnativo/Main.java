/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package javapingnativo;
import java.io.IOException;
import java.net.*;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author under
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String hosttoping = args[0];
        boolean status = true;
       while (status) {
            try {

                    status = InetAddress.getByName(hosttoping).isReachable(3000);
                } catch (IOException ex) {
                    Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
                    System.err.println("Error");
                    System.exit(1);
                }
       }
    }

}
