

package palindromes;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Main {

     static final char[] reverChars = new char[300];

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        reverChars['A']='A';
        reverChars['E']='3';
        reverChars['H']='H';
        reverChars['I']='I';
        reverChars['J']='L';
        reverChars['L']='J';
        reverChars['M']='M';
        reverChars['O']='O';
        reverChars['T']='T';
        reverChars['U']='U';
        reverChars['V']='V';
        reverChars['W']='W';
        reverChars['X']='X';
        reverChars['Y']='Y';
        reverChars['Z']='5';
        reverChars['1']='1';
        reverChars['2']='S';
        reverChars['3']='E';
        reverChars['5']='Z';
        reverChars['8']='8';

        while (sc.hasNext()) {
            String cadena = sc.next();
            boolean pal = true, mirr = true;

            int len = cadena.length();
            int half = len/2;
            if ((len & 1) == 1) {
                half++;
            }

            for (int i = 0,j = len-1 ; i < half; i++,j--) {
                if(pal) {
                    if(cadena.charAt(i) != cadena.charAt(j))
                        pal = false;
                }
                if(mirr) {
                    if(reverChars[cadena.charAt(i)] != cadena.charAt(j))
                        mirr = false;
                }
            }
            if(pal && mirr)
                  System.out.println(cadena+" -- is a mirrored palindrome.");
            else if(!pal && !mirr)
                  System.out.println(cadena+" -- is not a palindrome.");
            else if(pal && !mirr)
                  System.out.println(cadena+" -- is a regular palindrome.");
            else if(!pal && mirr)
                  System.out.println(cadena+" -- is a mirrored string.");
              System.out.println();
        }
    }

}
