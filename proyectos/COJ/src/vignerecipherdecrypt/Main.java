package vignerecipherdecrypt;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Main {

public static void main(String[] args) {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        while (sc.hasNext()) {
            String key = sc.next();
            if (key.equals("0")) {
                break;
            }
            String plainText = sc.next();

                StringBuilder solution = new StringBuilder(plainText.length());
                if(key.length() >= plainText.length()) {

                    for (int i = 0; i < plainText.length(); i++) {
                        int charVignered =  plainText.charAt(i) - (key.charAt(i) - 64);//ver abajo
                        if (charVignered < 65) {
                            charVignered = charVignered + 26;
                        }
                        solution.append((char) (charVignered));

                    }
                } else {
                    int largoKey = key.length();
                    int j = 0;
             for (int i = 0; i < plainText.length(); i++) {
                int charVignered = plainText.charAt(i) - (key.charAt(j) - 64);//ver abajo
                        if (charVignered < 65) {
                            charVignered = charVignered + 26;
                        }
                        solution.append((char) (charVignered));
                        j++;
                        if (j == largoKey) {
                            j = 0;
                        }

             }

            }
               System.out.println(solution.toString());
        }
    }

}
//IODX
//FTAGUAVMKILCKPRIJCHRJZIYUAXFNBSLNNXMVDVPXLERWDSL
//JJJJ
//OPQRHKLMN
/**
 * este metodo es para crackear el vigenere segun el ejercicio de la ACM, pues
 * en el vigenere decrypter original la resta aqui: (key.charAt(j) - 64) seria:
 * (key.charAt(j) - 65) dado q un A - A es un A, y no una Z como en el original
 */