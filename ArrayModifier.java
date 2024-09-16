package sprint;

import java.util.List;

public class ArrayModifier {

    public static List<Double> removeElementsBetween(List<Double> list, int index1, int index2) {

        /*
         * for (int i = index1; i < index2; i++) {
         * list.remove(i);
         * 
         * }
         */

         if (index1 < 0 && index2 < 0){
            return list;
         }

         if (index1 < 0) {
            index1 = 0;
         }
         if (index2 > list.size()) {
            index2 = list.size();
         }

        if (index1 > index2){
            int temp = index1;
            index1 = index2;
            index2 = temp;

        }

  

        list.subList(index1, index2 - 1).clear();
        ;

        return list;

    }

}
