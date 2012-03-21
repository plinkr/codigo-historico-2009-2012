/* 
 * File:   subtractiongame.c
 * Author: under
 *
 * Created on March 20, 2012, 10:59 PM
 */

#include <stdio.h>
#include <stdlib.h>

/*
 * 
 */
int main(int argc, char** argv) {
int k,l,m,num;
bool solution[1000010];
    scanf("%d %d %d",&k,&l,&m);
        for(int i = 0; i <= 1000000; i++)
		if(!solution[i]) {
                    solution[i + 1] = true;
                    solution[i + l] = true;
                    solution[i + k] = true;
                }

    while(m-->0)
    {
      scanf("%d",&num);
      if(solution[num])
           printf("A");
      else printf("B");
    }
    printf("\n");
    return (EXIT_SUCCESS);
}
