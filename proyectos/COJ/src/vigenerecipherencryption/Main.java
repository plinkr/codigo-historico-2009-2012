package vigenerecipherencryption;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {

//private static final char[] ALPHABET = { ' ' ,'A', 'B', 'C', 'D', 'E', 'F', 'G',
//                                         'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O',
//                                         'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W',
//                                         'X', 'Y', 'Z'};

    public static void main(String[] args) {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        while (sc.hasNext()) {
            String key = sc.next();
            if (key.equals("0")) {
                break;
            }
            String plainText = sc.next();
//                //char[] plainTextArray = plainText.toCharArray();
//                int[] cipherKeyNumerica = new int[plainText.length()];
//                for (int i = 0; i < cipherKeyNumerica.length; i++) {
//                    cipherKeyNumerica[i] = key.charAt(i) - 64;
//
//            }
                StringBuilder solution = new StringBuilder(plainText.length());
                if(key.length() >= plainText.length()) {
//                    char[] solution = new char[plainText.length()];

                    for (int i = 0; i < plainText.length(); i++) {
                        int charVignered = (key.charAt(i) - 64) + plainText.charAt(i);//el vigenere original es -65
                        if (charVignered > 90) {
                            charVignered = charVignered - 26;
                        }
                        solution.append((char) (charVignered));

                    }
                } else {
                    int largoKey = key.length();
                    int j = 0;
             for (int i = 0; i < plainText.length(); i++) {
                int charVignered = (key.charAt(j) - 64) + plainText.charAt(i);//el vigenere original es -65, goto down
                        if (charVignered > 90) {
                            charVignered = charVignered - 26;
                        }
                        solution.append((char) (charVignered));
                        j++;
                        if (j == largoKey) {
                            j = 0;
                        }

             }
               
            }
//               System.out.println(VIGNERE.length);
               System.out.println(solution.toString());
        }
    }

}
//down
/**
 * en el vigenere original, una A con una llave A se queda en A, usando la tabula
 * rasa original, esta version una A con una A es una B, por eso la resta original
 * seria -65 para q un A con llave A, resulte en un cipher A (esta variacion es
 * para hacer el ejercicio un poco diferente)
 */