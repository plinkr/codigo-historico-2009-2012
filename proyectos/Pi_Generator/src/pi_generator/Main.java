

package pi_generator;

import java.math.BigDecimal;

public class Main {
    public static void main(String args[]) throws NumberFormatException
{
        int digits = Integer.parseInt(args[0]);
        String pi = computePi(digits).toString();
        int freq[] = new int[10];
        for(int i = 0;i < 10;i++) freq[i] = 0;
        int c;
        for(int i = 0;i < pi.length();i++) {
            c = pi.charAt(i);
            if(c == '.') continue;
	//	if (c == '3' && pi.charAt(i+1) == '2' && pi.charAt(i+2) == '7' &&
	//	    pi.charAt(i+3) == '7' && pi.charAt(i+4) == '4' && pi.charAt(i+5) == '4')
	//	System.out.println("pos " + i);
            c -= '0';
            freq[c]++;
        }
	System.out.println(pi);
        for(int i = 0;i < 10;i++) {
            System.out.println("" + i + " " + freq[i]);
        }
    }

    private static final BigDecimal FOUR = BigDecimal.valueOf(4);

    private static final int roundingMode = BigDecimal.ROUND_HALF_EVEN;


    public static BigDecimal computePi(int digits) {
        int scale = digits + 5;
        BigDecimal arctan1_5 = arctan(5, scale);
        BigDecimal arctan1_239 = arctan(239, scale);
        BigDecimal pi = arctan1_5.multiply(FOUR).subtract(
                                  arctan1_239).multiply(FOUR);
        return pi.setScale(digits,
                           BigDecimal.ROUND_HALF_UP);

    }

    public static BigDecimal arctan(int inverseX,
                                    int scale)
    {
        BigDecimal result, numer, term;
        BigDecimal invX = BigDecimal.valueOf(inverseX);
        BigDecimal invX2 =
            BigDecimal.valueOf(inverseX * inverseX);

        numer = BigDecimal.ONE.divide(invX,
                                      scale, roundingMode);

        result = numer;
        int i = 1;
        do {
            numer =
                numer.divide(invX2, scale, roundingMode);
            int denom = 2 * i + 1;
            term =
                numer.divide(BigDecimal.valueOf(denom),
                             scale, roundingMode);
            if ((i % 2) != 0) {
                result = result.subtract(term);
            } else {
                result = result.add(term);
            }
            i++;
        } while (term.compareTo(BigDecimal.ZERO) != 0);
        return result;
    }
}

