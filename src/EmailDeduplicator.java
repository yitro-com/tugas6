// EmailDeduplicator.java
import java.io.*;
import java.util.*;

public class EmailDeduplicator {

    public static Set<String> deduplicate(List<String> emails) {
        Set<String> unique = new TreeSet<>(new EmailComparator());
        unique.addAll(emails);
        return unique;
    }

    public static void writeToFile(Set<String> emails, String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        for (String e : emails) {
            bw.write(e);
            bw.newLine();
        }
        bw.close();
    }
}
