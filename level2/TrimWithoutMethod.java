import java.util.Scanner;

class TrimWithoutMethod {

    public static int[] findTrimIndexes(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start <= end && text.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    public static String manualSubstring(String text, int start, int end) {
        String result = "";

        for (int i = start; i <= end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    public static boolean compare(String a, String b) {
        return a.equals(b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();

        int[] indexes = findTrimIndexes(text);

        String manual = manualSubstring(text, indexes[0], indexes[1]);
        String builtIn = text.trim();

        System.out.println("Manual Trim: " + manual);
        System.out.println("Built-in Trim: " + builtIn);
        System.out.println("Equal: " + compare(manual, builtIn));
    }
}
