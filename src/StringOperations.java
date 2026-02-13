import java.util.Scanner;

public class StringOperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // i) Change case
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        System.out.println("The string after changing the case is: " + str.toUpperCase());

        // ii) Reverse the string
        String reverse = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }
        System.out.println("The string after reversing is: " + reverse);

        // iii) Compare two strings
        System.out.print("Enter the second string for comparison: ");
        String str2 = sc.nextLine();

        int diff = str.compareTo(str2);
        System.out.println("The difference between ASCII value is: " + diff);

        // iv) Insert one string into another
        System.out.print("Enter the string to be inserted into first string: ");
        String insertStr = sc.nextLine();

        String result = str + " " + insertStr;
        System.out.println("The string after insertion is: " + result);

        // v) Convert to upper and lower case
        System.out.print("Enter a String: ");
        String str3 = sc.nextLine();

        System.out.println("Uppercase: " + str3.toUpperCase());
        System.out.println("Lowercase: " + str3.toLowerCase());

        // vi) Check character present and position
        System.out.print("Enter a String: ");
        String str4 = sc.nextLine();

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        int position = str4.indexOf(ch);

        if (position != -1)
            System.out.println("Position of entered character: " + position);
        else
            System.out.println("Character not found.");

        sc.nextLine(); // clear buffer

        // vii) Check palindrome
        System.out.print("Enter a String to check palindrome: ");
        String pal = sc.nextLine();

        String revPal = "";
        for (int i = pal.length() - 1; i >= 0; i--) {
            revPal += pal.charAt(i);
        }

        if (pal.equals(revPal))
            System.out.println("String is Palindrome.");
        else
            System.out.println("String is not Palindrome.");

        // viii) Count words, vowels and consonants
        System.out.print("Enter a String: ");
        String str5 = sc.nextLine();

        int vowels = 0, consonants = 0, words = 0;

        str5 = str5.toLowerCase();

        for (int i = 0; i < str5.length(); i++) {
            char c = str5.charAt(i);

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                vowels++;
            else if (c >= 'a' && c <= 'z')
                consonants++;
        }

        words = str5.trim().split("\\s+").length;

        System.out.println("Number of words: " + words);
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);

        sc.close();
    }
}
