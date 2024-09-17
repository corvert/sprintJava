package sprint;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StringToIntConverter {

    public List<Integer> convertStringListToIntList(List<String> input) {
       
        return input.stream().map(Integer::parseInt)
        //.map(i->Math.abs(i))
        .collect(Collectors.toList());
    }
    
}
