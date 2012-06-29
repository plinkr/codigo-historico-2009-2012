package newhouse;

import java.util.Scanner;
public class Main {

      static int recurseland(int[] freeland, int pos, int N) {
          int size = 1;
          if (freeland[pos] == 0) return size;
          int contdown = 0,contright = 0;
           for (int i = pos+1; i < N*N-pos; i++) {
            if (freeland[pos] == 1 && recurseland(freeland, i, N) == 1) {
//                contright++;
                return 1;
            }

          }
//          System.out.println(contright);
          return 0;
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
        int N = sc.nextInt();
        String[] land = new String[N];
        for (int j = 0; j < N; j++) {
            land[j] = sc.next();
            }
//        byte[] freelandbyte = new byte[N];
            int msize = N*N;
          int[] freeland = new int[msize];
//        StringBuilder[] freeland = new StringBuilder[N];

           // System.out.println(recurseland(land, N));
           int n2 = 0;
            for (int j = 0; j < N; j++) {
//                freeland[j] = new StringBuilder("");
                for (int k = 0; k < N; k++) {

                    if (land[j].charAt(k) == '.')
                        freeland[n2] = 1;
                    else freeland[n2] = 0;
                    n2++;
//                        freeland[j].append("1");
//                    else freeland[j][k] = 0;
//                    else freeland[j].append("0");

                }

            }
//        byte mask = 0;
//            for (int j = 0; j < N; j++) {
                for (int k = 0; k < msize; k++) {
                    System.out.print(freeland[k]);
                    if ((k+1)%N == 0) {
                        System.out.println("");
                    }

                }
           recurseland(freeland, 0, N);
             
//                System.out.println("");
//            }
//            for (int j = N; j > N; j--) {
//                for (int k = N; k > N; k--) {
//                    for (int l = 0; l < N; l++) {
//
//                if (land[N-j+l].charAt(N-k+l) == '.' && land[N-j].charAt(k+1) == '.' && land[N-j+1].charAt(k) == '.' && land[j+1].charAt(k+1) == '.') {
//                }
//                    }
//
//                }
//
//            }
    }
    }
}