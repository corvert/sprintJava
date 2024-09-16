package sprint;

import java.util.ArrayList;
import java.util.List;

public class ArrayFilter {
    public int[][] filterBySum(int[][] arr, int limit) {
      //  int[][] resultArr = new int[][] {};
       List<int[]> resultArr = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];

            }
            if (sum >= limit) {
              resultArr.add(arr[i]);
            }

        }

        return resultArr.toArray(new int[resultArr.size()][]);
    }

}
