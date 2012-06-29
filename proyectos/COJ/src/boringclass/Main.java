
package boringclass;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;


public class Main {

 	public static int primeFactors(int number) {
		int n = number;
		List<Integer> factors = new ArrayList<Integer>();

		for (int i = 2; i*i <= n; i++) {
			while (n % i == 0) {
				factors.add(i);
				n /= i;
			}
		}
                if (n > 1) factors.add(n);
                HashSet<Integer> hashSetRemoveDupes = new HashSet<Integer>(factors);

		return hashSetRemoveDupes.size();
	}

	public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
            int N = sc.nextInt();
            System.out.println(primeFactors(N));
        }
	}

}
