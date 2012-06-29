
package longestsquarefree;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {


    public static void main(String[] args) throws IOException {
   BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
   String s = br.readLine();
   int middle;
   
       middle = s.length()/2;
       int largox = 0;
       int pos = 0;
       int endp = 1;
       while (largox <= middle ) {
       while (s.contains(s.substring(pos, endp).concat(s.substring(pos, endp)))) {
           largox++;
           endp++;
       }
       if (largox == middle) break;
//       endp=1;
       pos++;
       }
        System.out.println(largox);
    }

}
//fucked