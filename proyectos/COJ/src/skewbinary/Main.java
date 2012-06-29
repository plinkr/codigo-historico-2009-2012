//1189: Skew Binary
//done
package skewbinary;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {


    public static void main(String[] args) throws IOException {
         BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
         char[] inchars = new char[35];
         while ((inchars = br.readLine().toCharArray()) != null) {
             if (inchars[0] == '0') break;
             int length = inchars.length, result = 0;
             for (int i = 0; i < length; i++) {
//                 inchars[i] -= '0';
                 result += (inchars[i]-'0')*(Math.pow(2,length-i)-1);
             }
             System.out.println(result);
         }
    }

}
