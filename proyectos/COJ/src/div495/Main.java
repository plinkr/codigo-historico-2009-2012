package div495;

import java.util.Scanner;


public class Main {

private static boolean divby11(String num) {
    int par = 0;
    int impar = 0;
    for (int i = 0; i < num.length(); i++) {
		if(i%2 == 0){
			par += num.charAt(i)-'0';
			}
			else {
				impar += num.charAt(i)-'0';
			}
			}
			int n = Math.abs(impar) - Math.abs(par);
			if(n == 0 || n%11 == 0)
				return true;
			else
				return false;

}

private static boolean divby9(String num) {

    while (num.length() > 1) {
    int sum = 0;
      for (int i = 0; i < num.length(); i++) {
               sum += num.charAt(i)- '0';
    }
               num = Integer.toString(sum);

    }
    if (Integer.parseInt(num) == 9) {
        return true;
    } else
        return false;

}

private static boolean divby5(String num) {

    if (num.charAt(num.length()-1)-'0' == 0 || num.charAt(num.length()-1)-'0' == 5) {
        return true;
    } else
        return false;
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testc = sc.nextInt();

        for (int i = 0; i < testc; i++) {
           String num = sc.next();
           if (num.length() <= 3 ) {
               if (Integer.parseInt(num) == 495 || Integer.parseInt(num) == 990 || Integer.parseInt(num) == 0) {
               System.out.println("YES");
               continue;
               } else { 
                   System.out.println("NO");
                   continue;
               }
           }
               if (divby5(num) && divby11(num) && divby9(num)) {
               System.out.println("YES");
           } else
                System.out.println("NO");
           
        }
    }

}
