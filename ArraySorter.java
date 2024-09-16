package sprint;

public class ArraySorter {

    public double[] sortArray(double[] arr) {

        double tmp = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    tmp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = tmp;

                }
            }
        }

        return arr;
    }

}
