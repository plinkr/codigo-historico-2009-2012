/*1238 - Factorial Again!
 * done
 */

package factorialagain;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
//import java.util.Scanner;



public class Main {


    public static void main(String[] args) throws IOException {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//            Scanner sc = new Scanner(br);
//            int n = sc.nextInt();
            int n = Integer.parseInt(br.readLine());
            while (n != 0) {
                int ans = 0;
                int i = 1;
                int f = 1;
                	while (n != 0) {
				ans += (n % 10) * f;
				i++;
				f *= i;
				n /= 10;
			}
                System.out.println(ans);
                n = Integer.parseInt(br.readLine());
        }
    }

}
/**

class Program {
    static void Main(string[] args) {
        string entrada;
        int longitud, fac;
        int factorial, resultado;
        while (true) {
            entrada = Console.ReadLine();
            if (entrada == "0") break;
            longitud = entrada.Length;
            fac = longitud;
            resultado = 0;
            for (int i = 0; i < longitud; i++) {
                factorial = 1;
                for (int j = 1; j <= fac; j++) {
                    factorial *= j;
                }
                resultado += int.Parse(entrada[i].ToString()) * factorial;
                fac--;
            }
            Console.WriteLine(resultado);
        }
    }
}


 */

/**
public class Main {

	void solve() throws IOException {
		int n = nextInt();
		while (n != 0) {

			int ans = 0;
			int i = 1;
			int f = 1;
			while (n != 0) {
				ans += (n % 10) * f;
				i++;
				f *= i;
				n /= 10;
			}
			out.println(ans);

			n = nextInt();
		}
	}

	private BufferedReader in;
	private PrintWriter out;
	private StringTokenizer st;

	private void eat(String str) {
		st = new StringTokenizer(str);
	}

	String next() throws IOException {
		while (!st.hasMoreTokens()) {
			String line = in.readLine();
			if (line == null) {
				return null;
			}
			eat(line);
		}
		return st.nextToken();
	}

	int nextInt() throws IOException {
		return Integer.parseInt(next());
	}

	long nextLong() throws IOException {
		return Long.parseLong(next());
	}

	double nextDouble() throws IOException {
		return Double.parseDouble(next());
	}

	public static void main(String[] args) throws IOException {
		new Main();
	}

	Main() throws IOException {
		Locale.setDefault(Locale.ENGLISH);
		in = new BufferedReader(new InputStreamReader(System.in));
		out = new PrintWriter(System.out);
		eat("");
		solve();
		in.close();
		out.close();
	}
}

 */