
package traversinggrid;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
            int row = sc.nextInt();
            int col = sc.nextInt();
                if (col > row || col == row) {
                    if (row % 2 != 0) {
                        System.out.println("R");
                        continue;
                    } else {
                        System.out.println("L");
                        continue;
                    }
                } else if (col % 2 != 0) {
                    System.out.println("D");
                    continue;
                } else {
                    System.out.println("U");
                    continue;
                }
            
        }
    }

}
/**
 * import java.util.LinkedList;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        LinkedList<String> resultado = new LinkedList<String>();
        int t = in.nextInt();
        while (t-- != 0) {
            int n = in.nextInt();
            int m = in.nextInt();
            if ((0 < n && n < 1000000001) && (0 < m && m < 1000000001)) {
                if (col > row || col == row) {
                    if (row % 2 != 0) {
                        resultado.add("R");
                    } else {
                        resultado.add("L");
                    }
                } else if (col % 2 != 0) {
                    resultado.add("D");
                } else {
                    resultado.add("U");
                }
            } else {
                System.out.println("Fuera de rango");
            }
        }
        while (!resultado.isEmpty()) {
            System.out.println(resultado.remove());
        }
    }
}

 */