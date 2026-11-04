package arrayandarraylist;

import java.util.Arrays;

class ReverseArray {
    public static void main(String[] args) {
        int[] arr = { 123, 456, 789, 12, 45, 3, 7, 2, 5 };

        System.out.println(Arrays.toString(arr));

        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void reverseArray(int[] arr) {
        int start = 0;
        int end = arr.length-1;

        // for (int i = 0; i < arr.length/2; i++) {
        //     if (start < end) {
        //         int temp = arr[start];
        //         arr[start] = arr[end];
        //         arr[end] = temp;
        //     }

        //     start++;
        //     end--;
        // }

        while (start < end) {

            swap(arr, start,end);
            start++;
            end--;
        }
    }


        static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;

    }
}
