// Checks whether two 1D arrays contain the same elements in the same order

import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        int[] a = {10, 20, 30};
        int[] b = {10, 20, 30};

        System.out.println(Arrays.equals(a, b));
    }
}