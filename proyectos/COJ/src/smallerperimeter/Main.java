
package smallerperimeter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;



public class Main {


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int testc = Integer.parseInt(br.readLine());
        int minsum = 301;
        for (int i = 0; i < testc; i++) {
            StringTokenizer stin = new StringTokenizer(br.readLine());
            int A = Integer.parseInt(stin.nextToken());
            int B = Integer.parseInt(stin.nextToken());
            int C = Integer.parseInt(stin.nextToken());
            int ApB = A + B;
            int ApC = A + C;
            int BpC = B + C;
            int ApBpC = ApB+C;
            if (ApB > C && ApC > B && BpC > A) {
				if (ApBpC < minsum)
					minsum = ApBpC;
			}
        }
        System.out.println(minsum);
    }

}
//send & solved