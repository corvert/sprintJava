package sprint;

import java.util.List;
import java.util.stream.Collectors;

public class StreamPolice {
    public List<Integer> processNumbers(List<Integer> numbers) {
        List<Integer> list = numbers.stream().filter(i -> i >= 0)
                .filter(i -> !(i % 5 == 0 && i % 10 != 0))
                .collect(Collectors.toList());

        return list;

    }

}
