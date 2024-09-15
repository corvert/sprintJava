package sprint;


public class ArrayAdder {
    public static int[] concatArrays(int[] arr1, int[] arr2) {
        int[] newArray = new int[arr1.length + arr2.length];
        int index = arr1.length;

        for (int i = 0; i < arr1.length; i++) {
            newArray[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            newArray[i + index] = arr2[i];
        }
        return newArray;
    }
}
