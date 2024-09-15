package sprint;



public class ArrayInitializer {
    public int[] fillArray(int max) {
        int[] numbers = new int[max];
        for (int i = 0; i < max; i++) {
            numbers[i]= i+1;
            
        }
        return numbers;
    }
}
