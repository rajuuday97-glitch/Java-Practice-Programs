import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CollectionsDemo {
    public static void main(String[] args) {

        // ArrayList - Allows duplicates
        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("Java");
        languages.add("C++");

        System.out.println("ArrayList: " + languages);

        // HashSet - Removes duplicates
        HashSet<String> uniqueLanguages = new HashSet<>();

        uniqueLanguages.addAll(languages);

        System.out.println("HashSet: " + uniqueLanguages);

        // HashMap - Stores key-value pairs
        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Ravi");
        students.put(102, "Kiran");
        students.put(103, "Rahul");

        System.out.println("HashMap: " + students);

        System.out.println("Student 102: " + students.get(102));

        languages.remove("Python");

        System.out.println("Updated List: " + languages);
    }
}

