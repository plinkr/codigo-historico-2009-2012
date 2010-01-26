/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package crackfreebsdmd5;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;


/**
 *
 * @author under
 */
public class FreeBSDMD5 {
 private String salto = "", hash2Crack;
 private BufferedReader diccioClaves;

    FreeBSDMD5(FileInputStream archivoEntrada, String hash2Crack) {
        diccioClaves = new BufferedReader(new InputStreamReader(archivoEntrada));
        salto = hash2Crack.substring(0,12);
        this.hash2Crack = hash2Crack;
//        hashStripped = hash2Crack.substring(12);
     
     }

    public void crackIt() {
        long startTime;
        float timeInSeconds;
        String claveFromDiccio = null;
    
        try {
            startTime = System.nanoTime();
            while ((claveFromDiccio = diccioClaves.readLine()) != null) {
//            MD5Crypt.md5_crypt(claveFromDiccio, salto);
       if ( hash2Crack.equals(MD5Crypt.md5_crypt(claveFromDiccio, salto)) ) {
           timeInSeconds = System.nanoTime() - startTime;
           System.out.println("CLAVE CRACKEADA!\n hash: '"+hash2Crack+"'\n clave: \"" +claveFromDiccio+ "\"");
           System.out.println("\nTiempo transcurrido: "+timeInSeconds/1000000000+" segundos.\n");
           break;
       }
              }
         diccioClaves.close();
} catch (IOException ex) {
            System.out.println("Ha ocurrido un error de Entrada/Salida, \n");
            return;
}
    }
}
