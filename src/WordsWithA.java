import java.util.List;

public class WordsWithA {
    public static void getWords(List<String> words){
        long count=words.stream()
                .filter(w->w.startsWith("A"))
                .count();

        System.out.println("COUNT: " + count);
    }
}
