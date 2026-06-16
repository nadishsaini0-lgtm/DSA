package Recursion;

public class removeDublicate {
    public static boolean map[] = new boolean[26];

    public static void remove(String str, int idx, String newstr) {
        if (idx == str.length()) {
            System.out.println(newstr);
            return;
        }
        char currentchar = str.charAt(idx);
        if (map[currentchar - 'a'] == true) {
            remove(str, idx + 1, newstr);
        } else {
            newstr += currentchar;
            map[currentchar - 'a'] = true;
            remove(str, idx + 1, newstr);
        }
    }

    public static void main(String args[]) {
        String str = "appnnacollege";
        remove(str, 0, "");
    }
}
