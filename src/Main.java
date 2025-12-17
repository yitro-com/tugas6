// MainEmail.java
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {

        List<String> emails = List.of(
                "Andi@gmail.com",
                "andi@gmail.com",
                "Budi@yahoo.com",
                "budi@yahoo.com",
                "cici@outlook.com"
        );

        Set<String> result = EmailDeduplicator.deduplicate(emails);
        EmailDeduplicator.writeToFile(result, "unique_emails.txt");

        System.out.println("Email unik & terurut:");
        for (String e : result) {
            System.out.println(e);
        }
    }
}
