import java.math.*;

public class BigNumbersDemo {
    public static void main(String[] args) {
        BigInteger a = new BigInteger("12345678901234567890");
        BigInteger b = new BigInteger("9876543210");
        System.out.println("a+b=" + a.add(b));
        System.out.println("a*b=" + a.multiply(b));

        BigDecimal x = new BigDecimal("0.1");
        BigDecimal y = new BigDecimal("0.2");
        BigDecimal z = x.add(y);
        System.out.println("0.1+0.2=" + z.toPlainString());

        BigDecimal d1 = new BigDecimal("1");
        BigDecimal d2 = new BigDecimal("3");
        System.out.println("1/3(half-up)=" + d1.divide(d2, 10, RoundingMode.HALF_UP));
    }
}
