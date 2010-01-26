/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package crackfreebsdmd5;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author under
 */
public class CrackFreeBSDMD5Main {
   
       /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // orden: a,e,i,o,u,nn
        final char[] tildes = { '\u00E1','\u00E9','\u00ED','\u00F3','\u00FA','\u00F1' };
        String hash2Crack = "", dicFile = "";
        switch(args.length) {
            case 3:
                break;
            case 1:
                if (args[0].equals("-h") || args[0].equals("--help")) {
                    ayuda();
                } else uso();
            default :   
                uso();
        }
        if (args[0].equals("-d")) {
            dicFile = args[1];
            hash2Crack = args[2];
        } else if (args[1].equals("-d")) {
            dicFile = args[2];
            hash2Crack = args[0];
        } else if (args[2].equals("-d")) {
            System.err.println("ERROR:\n   Debe especificar el diccionario a usar después del parámetro '-d'" +
                    "\nEJEMPLO:\n   java -jar CrackBSDMD5.jar -d dicc-file '$1$H3laUR8f$ULhjRA9bTZ6oefEU01izv1'");
            System.exit(1);
        }

        FileInputStream archivoEntrada = null;
        try {
         archivoEntrada = new FileInputStream(dicFile);
        } catch (FileNotFoundException ex) {
            System.err.println("ERROR:\n   No se pudo abrir el diccionario que proporcionó.");
            System.exit(1);
        }
        if (! checkeaElHash(hash2Crack)) showMess();
        loadModuloNativo();
        FreeBSDMD5 cracker = new FreeBSDMD5(archivoEntrada,hash2Crack);
        cracker.crackIt();
    }

    private static boolean checkeaElHash(String hash2Crack) {
           if (hash2Crack.length() != 34) {
           return false;
        }
           if (! hash2Crack.substring(0, 3).equals("$1$")) {
               return false;
           }
           String splitted[] = hash2Crack.split("\\$");
           for (int i = 2; i < splitted.length; i++) {
               System.out.println("---"+splitted[i]);
           }
//[$]1[$][a–zA–Z0–9./]{8}[$][a–zA–Z0–9./]{22}
//           if (! Pattern.matches("\\$1\\$3BgUkb74\\$fvk635gfco8.836ia8dAL/", hash2Crack)) {
//               if (! splitted[2].matches("[a–zA–Z0–9./]+")) {
//               return false;
//           }
           return true;
    }

    private static void loadModuloNativo() {
          File f;
       try {
                   f = new File("/home/under/Desktop/libxcrypt-src/libxcrypt-2.4/src/libMD5Crypt.so");
            if (f.canRead()) {
                System.load(f.getAbsolutePath());

                } else {
           System.err.println("ERROR:\n   No puedo leer la libreria requerida: "+ f.getAbsolutePath());
           System.exit(1);
                  }
       } catch(SecurityException e) {
           System.err.println("Ocurrió una excepción: "+e+"\n el programa terminará.");
       }
    }

private static void showMess() {
             System.err.println("ERROR:\n El Hash parece incorrecto." +
                    "\n Un hash FreeBSD-MD5 tiene el formato siguiente:" +
                    "\n Por Ejemplo: '$1$H3laUR8f$ULhjRA9bTZ6oefEU01izv1'" +
                    "\n               $1$ - El número mágico del hash." +
                    "\n                  H3laUR8f - La sal del Hash, + el signo '$'." +
                    "\n                           ULhjRA9bTZ6oefEU01izv1 - La clave encriptada." +
                    "\n Un total de 34 caracteres, 3 de ID, 8 de sal, 1 '$' y 22 de clave.");
             System.exit(1);
        }

public static void uso() {
    System.err.println("\nERROR:\n   Debe especificar el diccionario con las claves y el HASH a crackear...");
    System.err.println("EJEMPLO:\n   java -jar CrackBSDMD5.jar -d ~/dicc-file '$1$H3laUR8f$ULhjRA9bTZ6oefEU01izv1'" +
            "\nAYUDA:\n   java -jar CrackBSDMD5.jar -h");
    System.exit(1);
}

public static void ayuda() {
    System.out.println(" ______________________________________________________________________________");
    System.out.println("|                                                                              |");
    System.out.println("|Herramienta para atacar HASHES FreeBSD MD5 con Diccionario.                   |" +
            "\n|Útil para cuando se quiere atacar el HASH de una clave que tenga              |" +
            "\n|longitud mayor a 15 caracteres usando un diccionario.                         |" +
            "\n|Usa 'mkpasswd' como backend, este binario se encuentra en el paquete 'whois'  |" +
            "\n|y lo puede instalar mediante 'sudo apt-get install whois'                     |" +
            "\n|CrackBSDMD5 es lento y realmente orientado a probar esas claves que 'john'    |" +
            "\n|no crackea porque son muy largas (que tengan más de 15 caracteres)            |" +
            "\n|Para cualquier otro escenario, recomiendo usar 'John the Ripper'...           |");
    System.out.println("|______________________________________________________________________________|");
    System.out.println("USO:\n   java -jar CrackBSDMD5.jar [OPCIONES] {'hash a crackear'}" +
            "\n   java -jar CrackBSDMD5.jar -h|--help" +
            "\n   java -jar CrackBSDMD5.jar -d diccionario '$1$H3laUR8f$ULhjRA9bTZ6oefEU01izv1'" +
            "\nLas comillas simples '' son necesarias para evitar que el SHELL expanda el HASH");
    System.exit(0);
}
}
