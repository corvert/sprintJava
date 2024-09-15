package sprint;

public class WordCounter {
    public int countWords(String sentence) {
        if (sentence.isEmpty()){
            return 0;
        }
        if (sentence.isBlank()){
            return 0;
        }
        if (sentence == ""){
            return 0;
        }

        int countWords = 1;
     
        for (int i = 0; i < sentence.length(); i++) {
           
            if ((sentence.charAt(i) == ' ') && (sentence.charAt(i+1) != ' ')) {
                countWords++;
            }

        }

        return countWords;
    }
}
