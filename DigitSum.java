package sprint;

public class DigitSum {
    public static int sumOfDigits(int number){
        int sum = 0;
        if (number<0){
            number *= -1;
        }
        while (number >0) {
            int tmp = number%10;
            sum += tmp;
            number = number/10;
            
            
        }
        return sum;
    }
    
}
