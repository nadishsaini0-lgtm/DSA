package Recursion;

public class towerOfHanoi {
    public static void towerOfHano(int n, char src, char helper, char disk) {
        if (n == 1) {
            System.out.println("move disk " + n + " from" + src + " to " + disk);
            return;
        }
        towerOfHano(n - 1, src, disk, helper);
        System.out.println("move disk " + n + " from" + src + " to " + disk);
        towerOfHano(n - 1, helper, src, disk);

    }

    public static void main(String args[]) {
        int n = 3;
        towerOfHano(n, 'A', 'B', 'C');

    }
}