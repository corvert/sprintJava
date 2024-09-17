package sprint;

import java.util.List;
import java.util.Optional;

public class UsernameProcessor {

    public String findFirstUsername(List<String> usernames) {

        String result = usernames.stream().findFirst().orElse("Anonymous");

        return result;
        
    }
    
}
