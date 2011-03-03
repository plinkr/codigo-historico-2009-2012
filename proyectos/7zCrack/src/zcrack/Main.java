/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package zcrack;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 *
 * @author under
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException, InterruptedException {

        String dicFile = "", sevenzFile = "", claveFromDiccio = "";

         FileInputStream archivoEntrada = null;
         sevenzFile = args[1];
         dicFile = args[0];
        try {
         archivoEntrada = new FileInputStream(dicFile);
        } catch (FileNotFoundException ex) {
            System.err.println("ERROR:\n   No se pudo abrir el diccionario que proporcionó.");
            System.exit(1);
        }

         BufferedReader diccioClaves = new BufferedReader(new InputStreamReader(archivoEntrada));

        String Cmd = "7za t -y -p";
        Process process = null;
        Runtime runtime = Runtime.getRuntime();

        while ((claveFromDiccio = diccioClaves.readLine()) != null) {

        process = runtime.exec(Cmd+claveFromDiccio+" "+sevenzFile +" testmepassword/batchfile 2>&1");

        process.waitFor();
        
            if (process.exitValue()/*process.waitFor()*/ == 0)
            {
                System.out.println(claveFromDiccio);
                System.exit(0);
            }
        }

    }

}
