package sprint;

import java.util.List;

public class ListManipulator {

    public List<String> manipulateList(List<String> list) {

        list.set(0, "first");
        list.set(1, "The size of the list is " + list.size());
        list.set(list.size() - 1, "last");

        return list;
    }

}
