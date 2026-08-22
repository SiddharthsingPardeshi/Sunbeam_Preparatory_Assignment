import java.util.Scanner;


class AlphabetCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int[] count = new int[26];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // Convert lowercase to uppercase
            ch = Character.toUpperCase(ch);

            // Count only alphabets
            if (ch >= 'A' && ch <= 'Z') {
                count[ch - 'A']++;
            }
        }

        // Display only alphabets that occur
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                System.out.println((char) ('A' + i) + " : " + count[i]);
            }
        }

        sc.close();
    }
}
