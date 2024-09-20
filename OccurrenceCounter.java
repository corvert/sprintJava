package sprint;

public class OccurrenceCounter {
    public int countOccurrences(int[] arr, int element, int index) {
        if (arr == null || arr.length == 0 || index >= arr.length || index < 0) {
            return 0;
        }

        int count = countOccurrences(arr, element, index + 1);
        if (arr[index] == element) {
            count++;
        }

        return count;

    }

}
