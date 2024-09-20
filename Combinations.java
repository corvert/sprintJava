package sprint;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    public List<String> combN(int n) {
        List<String> combinations = new ArrayList<>();
        generateCombinations("", 0, n, combinations);
        return combinations;
    }

    private void generateCombinations(String current, int start, int n, List<String> combinations) {
        // Base case: if the length of the current combination is n, add it to the
        // result list
        if (current.length() == n) {
            combinations.add(current);
            return;
        }

        // Generate next digit starting from 'start' to '9'
        for (int i = start; i <= 9; i++) {
            generateCombinations(current + i, i + 1, n, combinations);
        }
    }

}
