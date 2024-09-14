package sprint;

public class AsciiAdder {
    public char addAscii (char letter, int number){
        int ascii = (int) letter;
        int result = ascii+number;
        return  (char) result;
    }
    
}
