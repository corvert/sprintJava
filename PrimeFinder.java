package sprint;

import java.util.ArrayList;
import java.util.List;

public class PrimeFinder {

    public static List<Integer> findPrimesUpTo(int limit) {

        List<Integer> primeNumbers = new ArrayList<>();

        for (int i = 2; i <= limit; i++) {
            if (isPrime(i)) {
                primeNumbers.add(i);

            }
        }

        return primeNumbers;

    }

    private static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                return false;
            }

        }
        return true;
    }

}
