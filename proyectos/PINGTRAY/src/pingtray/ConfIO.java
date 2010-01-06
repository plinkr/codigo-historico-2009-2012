/*
 * ConfIO.java
 *
 * Created on February 9, 2009, 7:52 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package pingtray;
 
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author under
 */
public class ConfIO {
    
    /** Creates a new instance of ConfIO */
    public ConfIO() {
       
    }
    
public static String doRead() {

        try {
        
            String inputFileName  = "pingtray.conf";
           
            FileReader inputFileReader   = new FileReader(inputFileName);
           
            BufferedReader inputStream   = new BufferedReader(inputFileReader);
           
           String inLine = null;

            while ((inLine = inputStream.readLine()) != null) {
                return inLine;
            }

            inputStream.close();

        } catch (IOException e) {

            System.out.println("IOException:");
            e.printStackTrace();
           
        }
return "192.168.1.1";
}

public static void doWrite(String ip) {

        try {
        
            String outputFileName = "pingtray.conf";

            FileWriter outputFileReader  = new FileWriter(outputFileName);

            PrintWriter outputStream  = new PrintWriter(outputFileReader);

            outputStream.println(ip);
            outputStream.println();

            outputStream.close();
 
        } catch (IOException e) {

            System.out.println("IOException:");
            e.printStackTrace();

        }

    }
}
