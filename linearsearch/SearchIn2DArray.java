package linearsearch;

import java.util.Arrays;

class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] arr2 = {
                { 12, 45, 66 },
                { 23, 56 , 890},
                { 11, 22, 33, 44,1234 }
        };

        int target = 56;

        int[] res = search(arr2, target);

        System.out.println(Arrays.toString(res));
        System.out.println(arr2[res[0]][res[1]]);

        int max = maxFind(arr2, target);
        System.out.println(max);
    }

    static int[] search(int[][] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }
    static int maxFind(int[][] arr, int target) {
        int maxVal = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] >= maxVal) {
                    maxVal = arr[i][j];
                }
            }
        }
        return maxVal;
    }

}
