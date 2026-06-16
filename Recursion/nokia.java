package Recursion;

public class nokia {
    public static String[] keypad = { ".;", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

    public static void printComb(String str, int idx, String combination) {
        if (idx == str.length()) {
            System.out.println(combination);
            return;
        }
        char currentchar = str.charAt(idx);
        String mapping = keypad[currentchar - '0'];
        for (int i = 0; i < mapping.length(); i++) {
            printComb(str, idx + 1, combination + mapping.charAt(i));
        }

    }

    public static void main(String args[]) {
        String str = "23";
        printComb(str, 0, "");
    }
}
