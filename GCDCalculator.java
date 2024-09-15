package sprint;

public class GCDCalculator {

    public int gcd(int a, int b) {
        if (a == 0) {
            return b;
        }
        return Math.abs(gcd(b % a, a));

    }

}
