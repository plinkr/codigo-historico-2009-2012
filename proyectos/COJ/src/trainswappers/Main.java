
package trainswappers;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;


public class Main {

    static int[] v = new int[50];
    static int i, j, k, size, swaps, aux;

    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(br);
        int testc = sc.nextInt();
        for (i = 0; i < testc; i++) {
            size = sc.nextInt();
            swaps = 0;
            for (j = 0;  j < size; j++) {
                v[j] = sc.nextInt();
            }
            bubbleSort();
            System.out.format("Optimal train swapping takes %d swaps.%n",swaps);
        }
    }
    private static void bubbleSort() {
       for(j = 0; j < size; j++)
        for(k = 0; k < size-1-j; k++)
            if(v[k] > v[k+1]){
                aux = v[k];
                v[k] = v[k+1];
                v[k+1] = aux;
                swaps++;
            }
    }

}
/**
 *
 * #include<cstdio>
#define MAX 50
int v[50];
int i, j,k,size, cases,swaps,aux;
void bubble(){
    for(j = 0; j < size; j++)
        for(k = 0; k < size-1-j; k++)
            if(v[k] > v[k+1]){
                aux = v[k];
                v[k] = v[k+1];
                v[k+1] = aux;
                swaps++;
            }
}
int main(void){
    scanf("%d",&cases);
    for(i = 0; i < cases; i++){
        scanf("%d",&size);
        swaps = 0;
        for(j = 0; j < size; j++) scanf("%d",&v[j]);
        bubble();
        printf("Optimal train swapping takes %d swaps.\n",swaps);
    }
    return 0;
}
 *
 *
 */