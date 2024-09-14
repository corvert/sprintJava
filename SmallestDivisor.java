package sprint;

public class SmallestDivisor {
    public int smallestDivisor(int number) {
        int result = 0;
        for (int i = number; i > 1; i--) {
            if (number % i == 0) {

                result = i;
            }
        }
        return result;
    }

}
