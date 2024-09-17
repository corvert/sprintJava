package sprint;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class NumberProcessor {

    public Optional<Integer> processNumbers(List<Integer> numbers) {
        return (numbers.stream()
        .filter(num -> num >= 10)
        .reduce((subtotal, element) -> subtotal * element));
    }

}
