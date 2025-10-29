package Ngoc_Duong;

import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        BubbleSort sorter = new BubbleSort();

        Integer[][] arrays = {
                {70, 61, 72, 83, 38},
                {7, 2, 76, 4, 99},
                {28, 9, 13, 78, 19},
                {68, 84, 41, 62, 18},
                {37, 57, 40, 13, 50}
        };

        for (Integer[] arr : arrays) {
            System.out.println("Original: " + Arrays.toString(arr));
            Integer[] sorted = sorter.sort(arr);
            System.out.println("Sorted: " + Arrays.toString(sorted));
            System.out.println();
        }
    }
}
