//1493 - Geometrical Task II

package geometricaltasktwo;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {


    public static void main(String[] args) throws IOException {
     BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
     double A, B, R;
     String[] S = br.readLine().split(" ");
     if (S[0].equalsIgnoreCase("circle")) {
         A = Double.parseDouble(S[1]);
         R = A*A*3.14;
         System.out.format("%.2f%n", R);
     } else if (S[0].equalsIgnoreCase("triangle")) {
         A = Double.parseDouble(S[1]);
         B = Double.parseDouble(S[2]);
         R = (A*B)/2;
         System.out.format("%.2f%n", R);
     } else if (S[0].equalsIgnoreCase("rhombus")) {
         A = Double.parseDouble(S[1]);
         B = Double.parseDouble(S[2]);
         R = (A*B)/2;
         System.out.format("%.2f%n", R);
     }
    }

}
/**
        public static void Main(string[] args)
        {
            double a, b, area;
            String[] aux=Console.ReadLine().Split();
            if (aux[0].Equals("circle"))
            {
                a=double.Parse(aux[1]);
                area=a*a*3.14;
                Console.WriteLine(area.ToString("#.00"));
            }
            else if(aux[0].Equals("triangle"))
            {
                a=double.Parse(aux[1]);
                b=double.Parse(aux[2]);
                area = (a*b)/2;
                Console.WriteLine(area.ToString("#.00"));
            }
            else if(aux[0].Equals("rhombus"))
            {
                a=double.Parse(aux[1]);
                b=double.Parse(aux[2]);
                area=(a*b)/2;
                Console.WriteLine(area.ToString("#.00"));
            }
            Console.ReadLine();
        }
 */