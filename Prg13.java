import java.util.HashSet;

class DuplicateStrings {
    public static void main(String[] args) {

        String[] names = {
            "Java", "Python", "Java", "C++", "Python", "HTML"
        };

        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();

        for (String name : names) {
            if (!seen.add(name)) {
                duplicates.add(name);
            }
        }

        System.out.println("Duplicate strings:");

        for (String name : duplicates) {
            System.out.println(name);
        }
    }
}