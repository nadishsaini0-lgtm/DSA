package Backtrack;

public class abcComb {
    public static void comb(String str, int idx, String perm) {
        if (str.length() == 0) {
            System.out.println(perm);
            return;

        }
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            String newstr = str.substring(0, i) + str.substring(i + 1);
            comb(newstr, idx + 1, perm + currentChar);
        }
    }

    public static void main(String args[]) {
        String str = "ABC";
        comb(str, 0, "");

    }
}
