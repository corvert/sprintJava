package sprint;

import java.util.stream.IntStream;

public class Factorial {
    public int calculateFactorial(int n) {
        return frac(n);
    }

    private int frac(int num){
        int result = 1;
        if (num <0){
            return 0;
        }
        /*
        for (int i = num; i > 1; i--) {
            result *= i;
        }
            */
        return IntStream.rangeClosed(1, num).reduce(1, (a,b)->a*b);
    }
    
}
