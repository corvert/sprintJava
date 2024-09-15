package sprint;

import java.util.List;

public class ListManipulator {

    public List<String> manipulateList(List<String> list) {

        if(list.isEmpty()){
            list.add("first");
            return list;
        }

        if (list.size() == 1){
            list.set(0, "first");
            return list;
        }

        if (!list.isEmpty()) {

            list.remove(list.size() - 1);
            list.set(list.size() - 1, "The size of the list is " + list.size());
            list.add("last");
            list.set(0, "first");

            return list;
        }
        return list;
    }

}
