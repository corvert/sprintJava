package sprint;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmailDomainExtractor {

    public List<String> extractDomains(List<String> emails) {

        // List<String> result = Stream.of(emails.split("@"))

        return emails.stream()
                .filter(email -> email.indexOf("@") == email.lastIndexOf("@"))
                .map(email -> email.substring(email.indexOf("@") + 1).toLowerCase()) // +1 means after @
                .filter(item -> (!item.equals(""))) //removes empty string
                .distinct() // Remove any duplicate domains
                
                .collect(Collectors.toList());

    }

}
