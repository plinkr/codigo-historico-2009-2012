
package binary2roman;

import java.util.Scanner;


public class Main {

    private static final String[] ROMAN = { "M", "CM", "D", "CD", "C", "XC", "L",
                                           "XL", "X", "IX", "V", "IV", "I" };
    private static final int[]  DECIMAL = { 1000, 900, 500, 400,  100,   90,  50,
                                           40,   10,    9,   5,   4,    1 };

    public static String binaryToRoman(int decimal2convert) {
        if ( decimal2convert == 4000) {
            return "MMMM";
        }
        String roman = "";

        for (int i = 0; i < ROMAN.length; i++) {
            while (decimal2convert >= DECIMAL[i]) {
                decimal2convert -= DECIMAL[i];
                roman  += ROMAN[i];
            }
        }
        return roman;
    }
    public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
      int testc = sc.nextInt();
        for (int i = 0; i < testc; i++) {
            int decimal2convert = Integer.parseInt(sc.next(), 2);

            System.out.println(binaryToRoman(decimal2convert));
        }

    }

}
/**
 *             String dayToSearch;
            dayToSearch = "tomorrow";
            String command = "date -d " + dayToSearch + " %d/%m/%y";
            Process child = Runtime.getRuntime().exec(command);
            InputStream inputstream = child.getInputStream();
            Scanner sc = new Scanner(inputstream);
            String testc = sc.next();
            BufferedReader in = new BufferedReader(new FileReader("horario"));
            StringTokenizer st = new StringTokenizer(in.readLine());
            while (st.hasMoreTokens()) {

                if (st.nextToken().equals(testc)) {

                }
            }
        } catch (IOException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
 */