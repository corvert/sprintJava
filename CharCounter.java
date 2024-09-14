package sprint;

public class CharCounter {
    public int countOccurrences(String input, char target){
        String newString = input.toLowerCase();
        int sum = 0;
        for (int i = 0; i < input.length(); i++) {
            if (newString.charAt(i) == target){
                sum++;
            }
            
        }
        return sum;
    }
    
}
