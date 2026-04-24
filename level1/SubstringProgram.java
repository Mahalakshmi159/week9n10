import java.util.Scanner;

class SubstringProgram {

    public static String getSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String s1, String s2) {
        return s1.equals(s2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String userSubstring = getSubstring(text, start, end);
        String builtInSubstring = text.substring(start, end);

        System.out.println("Manual Substring: " + userSubstring);
        System.out.println("Built-in Substring: " + builtInSubstring);

        System.out.println("Are equal: " + compareStrings(userSubstring, builtInSubstring));
    }
}
