//1483 - Geometrical Task I

package geometricaltaskone;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {


    public static void main(String[] args) throws IOException {
     BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
     double A, B, R;
     String[] S = br.readLine().split(" ");
     if (S[0].equalsIgnoreCase("square")) {
         A = Double.parseDouble(S[1]);
         R = A*A;
         System.out.println((int)R);
     }
     else if (S[0].equalsIgnoreCase("rectangle")) {
         A = Double.parseDouble(S[1]);
         B = Double.parseDouble(S[2]);
         R = A*B;
         System.out.println((int)R);
     }
    }

}
/**
 *     class Program
    {
        public static void Main(string[] args)
        {
            double a, b, area;
            String[] aux=Console.ReadLine().Split();
            if (aux[0].Equals("square"))
            {
                a=double.Parse(aux[1]);
                area=a*a;
                Console.WriteLine(area);
            }
            else if(aux[0].Equals("rectangle"))
            {
                a=double.Parse(aux[1]);
                b=double.Parse(aux[2]);
                area = (a*b);
                Console.WriteLine(area);
            }
        }
    }
 */