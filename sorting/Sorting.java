package sorting;

import java.util.Arrays;

class Sorting {

    public static void main(String[] args) {

        // int[] arr = {-2,45,67,8,23,45,12};
        // int[] arr = { 1, 2, 3, -9, 4, 58, 89 };
        int[] arr = { 3, 5, 1, 2, 4 };
        insertion(arr);
        System.out.println(Arrays.toString(arr));

    }

    static int[] cyclicSort(int[] arr) {
        int currentIndex = 0;
        while (currentIndex < arr.length) {
            int correctIndex = arr[currentIndex] - 1;

            if (arr[currentIndex] != correctIndex) {
                int temp = arr[currentIndex];
                arr[currentIndex] = arr[correctIndex];
                arr[correctIndex] = temp;
            }else{
                currentIndex++;
            }

        }

        return arr;
    }

    static int[] insertion(int[] arr) {
        for (int i = 0; i <= arr.length - 2; i++) {
            for (int j = i + 1; j >= 1; j--) {
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j - 1];
                    arr[j - 1] = arr[j];
                    arr[j] = temp;
                } else {
                    break;
                }
            }

        }
        return arr;
    }

    static int[] selectionSort(int[] arr) {

        for (int i = 0; i <= arr.length - 1; i++) {
            int last = arr.length - 1 - i;
            int maxIndex = findMaxIndex(arr, 0, last);

            int temp = arr[maxIndex];
            arr[maxIndex] = arr[last];
            arr[last] = temp;

        }

        return arr;
    }

    static int findMaxIndex(int[] arr, int start, int last) {
        int max = start;
        for (int i = start; i <= last; i++) {
            if (arr[max] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

    static int[] bubbleSort(int[] arr) {
        boolean swap = false;

        for (int i = 0; i <= arr.length - 1; i++) {
            for (int j = 1; j <= arr.length - 1 - i; j++) {
                if (arr[j - 1] > arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                    swap = true;
                }
            }
            if (!swap) {
                break;
            }
        }

        return arr;
    }

}
