package goldbachsconjecture;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {
    final static int MAX = 1000001;
    static int i,j,n, lim = 1001, pos = 0;
    static int[] primes = new int[78498];
    static boolean[] cribaPrimes = new boolean[MAX];

    static void criba() {
        primes[0] = 2;
        for (i = 4; i < MAX; i+=2) {
            cribaPrimes[i] = true;
        }
        for (i = 3; i < MAX; i+=2) {
            if(!cribaPrimes[i]) {
                primes[++pos] = i;
                if (i < lim) for(j = i*i; j < MAX; j+=i) cribaPrimes[j] = true;
            }
        }
    }

    public static void main(String[] args) {
            criba();
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            Scanner sc = new Scanner(br);
            while((n = sc.nextInt()) > 0)  {
                for(i = 0; cribaPrimes[n-primes[i]];i++);
                System.out.printf("%d = %d + %d\n",n,primes[i],n-primes[i]);
                
            } 
    }

}
/**
int i,j,n, lim = 1001, pos = 0, count;
int primes[78498];
bool sieve[MAX];
void build_sieve(){
    primes[0] = 2;
    for(i = 4; i < MAX; i+=2) sieve[i] = true;
    for(i = 3; i < MAX; i+=2)
        if(!sieve[i]){
            primes[++pos] = i;
            if(i < lim) for(j = i*i; j < MAX; j+=i) sieve[j] = true;
        }
}
int main(void){
build_sieve();
    scanf("%d",&n);
    while(n){
        count = 0;
        for(i = 0; primes[i] <= n/2 ;i++) if(!sieve[n-primes[i]]) count++;
        printf("%d\n",count);
        scanf("%d",&n);
    }
    return 0;
}
 */
//incomplete