package sorting;

import java.util.Arrays;

class BubbleSort {

    public static void main(String[] args) {

        // int[] arr = {-2,45,67,8,23,45,12};
        int [] arr = {1,2,3,4,58,89};
        int[] abc = bubbleSort(arr);
        System.out.println(Arrays.toString(arr));

    }

    static int[] bubbleSort(int[] arr) {
        boolean swap = false;

        for (int i = 0; i <= arr.length - 1; i++) {
            for (int j = 1; j <= arr.length - 1 - i; j++) {
                if (arr[j-1]>arr[j]) {
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1]  =temp;
                    swap=true;
                }
            }
            if (!swap) {
                break;
            }
        }

        return arr;
    }

}
