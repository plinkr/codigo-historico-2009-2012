package kimbits;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Main {

    	public static int choose(int a, int b) {
		long num = 1;
		b = Math.min(b, a - b);
		int diff = a - b;
		int c = 1;
		for (; a > diff; a--, c++) {
			num *= a;
			if (c <= b) {
				num /= c;
			}
		}
		for (; b > c; b--) {
			num /= b;
		}
		int changelong = (int) num;
		return changelong;
	}

	public static void main(String[] args) throws IOException {

		BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
		PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

		StringTokenizer st = new StringTokenizer(in.readLine());
		int length = Integer.parseInt(st.nextToken());
		int num1 = Integer.parseInt(st.nextToken());
		long nth = Long.parseLong(st.nextToken()) - 1;

		for (int a = length - 1; a >= 0; a--) {
			int x = 0;
			for (int b = Math.min(num1, a); b >= 0; b--) {
				x += choose(a, b);
			}

			if (x <= nth) {
				out.print(1);
				num1--;
				nth -= x;
			} else {
				out.print(0);
			}
		}

		out.println();
		out.close();
		System.exit(0);

	}

}