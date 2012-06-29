
package primepath;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {


    public static void main(String[] args) {
        int limite = 10000;
        boolean[] primes = new boolean[limite+1];
        int limite2 = 100;
        ArrayList<Integer> divisores = new ArrayList<Integer>();

        for ( int i = 2; i <= limite2; i++ ) {
            if (!primes[i]) {
                for (int j = i; i * j <= limite; j++)
                    primes[i*j] = true;
            }
        }

        for ( int i = 1001; i < 9999; i = i + 2 ) {
            if ( !primes[i] )
                divisores.add(i);
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
            int firstPrime = sc.nextInt();
            int secondPrime = sc.nextInt();

        }
    }

}
//incomplete