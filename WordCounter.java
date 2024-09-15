package sprint;

public class WordCounter {
    public int countWords(String sentence) {
        if (sentence.isEmpty() || sentence == null){
            return 0;
        }
  

        int countWords = 0;
        boolean isWord = false;
     
        for (int i = 0; i < sentence.length(); i++) {
           
          if (Character.isLetter(sentence.charAt(i))){
            if(!isWord){
                isWord = true;
                countWords++;
            }
          }else{
            isWord = false;
          }

        }

        return countWords;
    }
}
