
package asencoingtowers;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int K = sc.nextInt();
        int L = sc.nextInt();
        int M = sc.nextInt();
        boolean[] solution = new boolean[1000010];
        int[] coinsM = new int[M];
        for (int i = 0; i < coinsM.length; i++) {
            coinsM[i] = sc.nextInt();
        }

        solution[0] = false;

        for (int i = 0; i <= 1000000; i++) {
        if (!solution[i]) {
        solution[i + 1] = true;
        solution[i + L] = true;
        solution[i + K] = true;
        }

        }
        for (int i = 0; i < coinsM.length; i++) {


        if (solution[coinsM[i]]) {
            System.out.print("A");
        } else {
            System.out.print("B");
        }
      }

        System.out.println("");
    }


}
