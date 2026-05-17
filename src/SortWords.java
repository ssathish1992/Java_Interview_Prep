import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortWords {

    public static void main(String[] args) {

        List<String> words = new ArrayList<>();

        words.add("Banana");
        words.add("Apple");
        words.add("Mango");
        words.add("Orange");

        Collections.sort(words);

        System.out.println(words);
    }
}