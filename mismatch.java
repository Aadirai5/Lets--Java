// Finds the first index where two arrays differ.

import java.util.Arrays;

class Main {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 40};
        int[] b = {10, 20, 50, 40};

        int index = Arrays.mismatch(a, b);

        System.out.println("Mismatch index = " + index);
    }
}