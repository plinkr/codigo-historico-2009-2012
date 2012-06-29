package stringsobits;

//
//import java.util.Arrays;
//import java.util.Scanner;
//
//public class Main {
//	public static void main(String[] args) {
//		Scanner in = new Scanner(System.in);
//		int N = in.nextInt();
//		int L = in.nextInt();
//		long I = in.nextLong();
//
//		long cnt = 1;
//		// algo 1
//		long[][] A = new long[N + 1][N + 1];
//		A[0][0] = 1;
//		int s = 0, d = 0;
//		int lastS = 0, lastD = 0;
//		for (s = 1; s <= N; s++) {
//			for (d = 1; d <= s; d++) {
//				A[s][d] = A[s-1][d-1] + A[s-1][d];
//				if (d <= L && cnt + A[s][d] <= I)
//					cnt += A[s][d];
//
//				if (cnt + A[s][d] > I)
//					break;
//				else {
//					lastS = s;
//					lastD = d;
//				}
//			}
//			if (cnt >= I) break;
//		}
//
////		System.out.println(s + " " + d);
////		System.out.println(lastS + " " + lastD);
//
//
//		char[] A1 = new char[lastD];
//		char[] A0 = new char[lastS - lastD];
//		Arrays.fill(A1, '1');
//		Arrays.fill(A0, '0');
//
//		String snum = String.valueOf(A1) + String.valueOf(A0);
//		long num = Long.parseLong(snum, 2);
//
//		// algo 2
//		while (true) {
//			if (cnt == I) break;
//			long bc = Long.bitCount(++num);
//			if (bc <= L) cnt++;
//		}
//		String ret = Long.toBinaryString(num);
//		int rest = N - ret.length();
//		char[] A3 = new char[rest];
//		Arrays.fill(A3, '0');
//		ret = String.valueOf(A3) + ret;
//		System.out.println(ret);
//	}
//}


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {
    private static int S, L;
    private static long I;
    private static StringBuffer answer = new StringBuffer();

    private static long[][] size;
    private static long unknownSize = -1;

    private static long findSize(int s, int l)  {
        if (size[s][l] != unknownSize) {
            return size[s][l];
        } else {
            size[s][l] = findSize(s - 1, l) + findSize(s - 1, l - 1);
            return size[s][l];
        }
    }

    private static void findAnswer(int s, int l, long i) {
        if (s == 1) {
            if (i == 1) {
                answer.append('0');
            } else {
                answer.append('1');
            }
        } else {
            if (i <= findSize(s - 1, l)) {
                answer.append('0');
                findAnswer(s - 1, l, i);
            } else {
                answer.append('1');
                findAnswer(s - 1, l - 1, i - findSize(s - 1, l));
            }
        }

    }

    public static void main(String[] args) throws IOException {

        BufferedReader fr = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(fr.readLine());
        S = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());
        I = Long.parseLong(st.nextToken());

        size = new long[S + 1][L + 1];
        for (int i = 1; i <= S; i++) {
            Arrays.fill(size[i], unknownSize);
        }
        Arrays.fill(size[1], 2);
        for (int i = 1; i <= S; i++) {
            size[i][0] = 1;
        }

        findAnswer(S, L, I);

        System.out.println(answer);

    }


}