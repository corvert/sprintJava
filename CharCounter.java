package sprint;

public class CharCounter {
    public int countOccurrences(String input, char target){
        String newString = input.toLowerCase();
        char newTarget = Character.toLowerCase(target);
        int sum = 0;
        for (int i = 0; i < input.length(); i++) {
            if (newString.charAt(i) == newTarget){
                sum++;
            }
            
        }
        return sum;
    }
    
}
