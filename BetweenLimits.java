package sprint;

public class BetweenLimits {

    public String findRange(char from, char to) {
        String result = "";

        if (from > to){
            char temp = from;
            from = to;
            to = temp;
    }
          
    
            for (int i = from+1; i < to; i++) {
               result += (char)i;
               
                
            
        }
        return result;
    }
    
}
