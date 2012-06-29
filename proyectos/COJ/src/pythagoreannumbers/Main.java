package pythagoreannumbers;

import java.io.BufferedReader;
import java.io.InputStreamReader;
//import java.util.Arrays;
import java.util.Scanner;


public class Main {


    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        //int[] aux = new int[3];
        while (!sc.hasNext("0")) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
           // Arrays.sort(aux);
            if (a == Math.sqrt(b*b+c*c) || b == Math.sqrt(a*a+c*c) || c == Math.sqrt(b*b+a*a)) {
                System.out.println("right");
            } else System.out.println("wrong");
        }
    }
}
