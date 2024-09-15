package sprint;

public class WordCounter {
    public int countWords(String sentence) {

        int countWords = 1;
     
        for (int i = 0; i < sentence.length(); i++) {
           
            if ((sentence.charAt(i) == ' ') && (sentence.charAt(i+1) != ' ')) {
                countWords++;
            }

        }

        return countWords;
    }
}
