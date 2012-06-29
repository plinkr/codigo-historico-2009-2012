//1357 - Being Late

package beinglate;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
//import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//            Scanner sc = new Scanner(br);
            String line;
            while ((line = br.readLine()) != null ) { //aqui para correrlo necesito un br.readLine().trim(), pero en el coj, da error, no puedo trimearle los espacios
                int testc = Integer.parseInt(line);
                int a, b, fin, actual, acum = 0;
                for (int i = 0; i < testc; i++) {
                StringTokenizer lineTokens = new StringTokenizer(br.readLine());
                a = Integer.parseInt(lineTokens.nextToken());
                b = Integer.parseInt(lineTokens.nextToken());
                fin = 60 * a + b;
                a = Integer.parseInt(lineTokens.nextToken());
                b = Integer.parseInt(lineTokens.nextToken());
                actual = 60 * a + b;
                if (actual > fin) {
                    acum += actual - fin;
                }
                }
                System.out.println(acum/testc);
            }
    }

}
