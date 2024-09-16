package sprint;

public class StringConcatenator {
    public static String concatenate(String... lists) {

        String toString = String.join("", lists);

        return toString;
    }

}
