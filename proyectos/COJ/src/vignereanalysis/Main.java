
package vignereanalysis;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Main {


    private static String vigeneredDecrypt(String cipherText, String key) {

               StringBuilder textDecrypted = new StringBuilder(cipherText.length());
                if(key.length() >= cipherText.length()) {

                    for (int i = 0; i < cipherText.length(); i++) {
                        int charVigenered =  cipherText.charAt(i) - (key.charAt(i) - 64);
                        if (charVigenered < 65) {
                            charVigenered = charVigenered + 26;
                        }
                        textDecrypted.append((char) (charVigenered));

                    }
                } else {
                    int largoKey = key.length();
                    int j = 0;
             for (int i = 0; i < cipherText.length(); i++) {
                int charVigenered = cipherText.charAt(i) - (key.charAt(j) - 64);
                        if (charVigenered < 65) {
                            charVigenered = charVigenered + 26;
                        }
                        textDecrypted.append((char) (charVigenered));
                        j++;
                        if (j == largoKey) {
                            j = 0;
                        }

             }

            }
        return textDecrypted.toString();
    }

    public static void main(String[] args) {
                 BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        while (sc.hasNext()) {
            int keylength = sc.nextInt();
            if (keylength == 0) {
                break;
            }
            String W1 = sc.next();
            String W2 = sc.next();
            String cipherText = sc.next();
            if(W1.length() + W2.length() > cipherText.length()) {
                System.out.println("impossible");
                continue;
            }


           //prueba
            StringBuilder solution = new StringBuilder(cipherText.length());
                for (int i = 0; i < cipherText.length(); i++) {
                        int charVignered =  cipherText.charAt(i) - ("IODXIODXIODXIODXIODXIODXIODXIODXIODXIODXIODXIODX".charAt(i) - 64);
                        if (charVignered < 65) {
                            charVignered = charVignered + 26;
                        }
                        solution.append((char) (charVignered));

                    }
            System.out.println(solution.toString());
            //end prueba
        }
    }

}
