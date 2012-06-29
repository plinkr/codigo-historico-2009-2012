/*
   int v[512];
    bool seen[1000000];
    int main(void){
        int T; scanf("%d", &T);
        while(T--){
            int n; scanf("%d", &n);
            for(int i = 0; i < n; ++i) scanf("%d", &v[i]);
            bool found = false;
            for(int i = 1; !found; ++i){
                found = true;
                for(int j = 0; j < i; ++j) seen[j] = 0;
                for(int j = 0; found && j < n; ++j){
                    int mod = v[j] % i;
                    found &= !seen[mod];
                    seen[mod] = true;
                }
                if(found) printf("%d\n", i);
            }
        }
        return 0;
    }
 */

package reducedidnumbers;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] v = new int[512];
        boolean[] seen = new boolean[1000000];
        Scanner sc = new Scanner(System.in);
        int testc = sc.nextInt();
        while (testc-- > 0) {
            int G = sc.nextInt();
            for (int i = 0; i < G; ++i) {
                v[i] = sc.nextInt();
            }
            boolean found = false;
            for (int i = 1; !found; ++i) {
                found = true;
                for (int j = 0; j < i; ++j) {
                    seen[j] = false;
                }
                for (int j = 0; found && j < G; ++j) {
                    int mod = v[j] % i;
                    found &= !seen[mod];
                    seen[mod] = true;
                }
                if(found) System.out.format("%d%n", i);
            }

        }

    }

}
