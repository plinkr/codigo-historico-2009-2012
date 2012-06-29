

package lastdigitAxorB;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Scanner;


public class Main {


    public static void main(String[] args) {
       BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            Scanner sc = new Scanner(br);
            int testc = sc.nextInt();
            for (int i = 0; i < testc; i++) {
            BigInteger  A  = sc.nextBigInteger();
            int B = sc.nextInt();

            BigInteger result = A.pow(B);
            String resultString = result.toString();
                System.out.println(resultString.charAt(resultString.length()-1));
        }
    }

}
//incomplete