
package curiousgame;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Main {


    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
            int numberPiles = sc.nextInt();
            boolean slavko = true;
            int stones = 1;
            for (int j = 0; j < numberPiles; j++) {
                int stonesTemp = sc.nextInt();
                if (stonesTemp > stones) {
                    slavko = false;
                    stones = stonesTemp;
//                    break;
                }
            }
            if (slavko && numberPiles%2==0) {
//                for(;;) {}
                System.out.println("SLAVKO");
                continue;
            }
           System.out.println("MIRKO");
        } 
    }

}
//incomplete ... tofix