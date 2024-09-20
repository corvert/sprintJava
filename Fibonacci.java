package sprint;

import java.util.stream.Stream;

public class Fibonacci {
    public int calculateFibonacci(int n) {
        if (n<0){
            return -1;
        }
        return Stream.iterate(new int[]{0, 1}, a -> new int[]{a[1], a[0] + a[1]})
            .limit(n+1)
            .map(a->a[0])
            .max(Integer::compareTo)
            .orElseThrow();
    }
    
}
