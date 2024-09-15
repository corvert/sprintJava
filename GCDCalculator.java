package sprint;

public class GCDCalculator {
    int result = 0;

    public int gcd(int a, int b) {
        if (a > b) {
            for (int i = 1; i < a; i++) {
                if ((a % i == 0) && (b % i == 0)) {
                    result = i;
                }

            }
            for (int i = 1; i < b; i++) {
                if ((a % i == 0) && (b % i == 0)) {
                    result = i;
                }
            }
        }
        return result;
    }

}
