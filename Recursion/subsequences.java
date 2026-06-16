package Recursion;

public class subsequences {
    public static void sub(String str, int idx, String newstr)// ,hatchset<String> set)
    {
        if (idx == str.length()) {
            /*
             * if (set.contains(newstr)) {
             * return;
             * } else {
             * set.add(newstr);
             * }
             */
            System.out.println(newstr);
            return;
        }
        sub(str, idx + 1, newstr + str.charAt(idx));
        sub(str, idx + 1, newstr);
    }

    public static void main(String args[]) {
        String str = "abc";
        // HashSet<String> set = new HashSet<>();
        sub(str, 0, "");
    }

}
