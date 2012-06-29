
package dmatrix;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;


public class Main {

   public static BigInteger factorial(int N) {
        BigInteger result = BigInteger.ONE;
        for ( int i = 2 ; i <= N ; i++ ) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
    
    public static int primeFactors(BigInteger number) {
		BigInteger n = number;
		List<BigInteger> factors = new ArrayList<BigInteger>();
                while (n.mod(BigInteger.valueOf(2)).compareTo(BigInteger.ZERO) == 0) {
                    factors.add(BigInteger.valueOf(2));
                    n = n.divide(BigInteger.valueOf(2));
                }
		for (BigInteger i = BigInteger.valueOf(3); i.pow(2).compareTo(n) <= 0; i = i.add(BigInteger.valueOf(2))) {
			while (n.mod(i).compareTo(BigInteger.ZERO) == 0) {
				factors.add(i);
				n = n.divide(i);
			}
		}
                if (n.compareTo(BigInteger.ONE) > 0) factors.add(n);
                HashSet<BigInteger> hashSetRemoveDupes = new HashSet<BigInteger>(factors);
		return hashSetRemoveDupes.size();
	}

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
            int N = sc.nextInt();
            BigInteger A = factorial(N);
            int D = primeFactors(A);
            System.out.println(D);
        }
    }

}
