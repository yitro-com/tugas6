// EmailComparator.java
import java.util.Comparator;

public class EmailComparator implements Comparator<String> {

    @Override
    public int compare(String e1, String e2) {
        return e1.toLowerCase().compareTo(e2.toLowerCase());
    }
}
