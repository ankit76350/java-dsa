import java.util.Arrays;

class BinerySearching {
    public static void main(String[] args) {
        int[][] matrix = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };
        int target = 16;

        int[] ans = binarySearching(matrix, target);

        System.out.println(Arrays.toString(ans));
    }

    static int[] binarySearching(int[][] matrix, int target) {
        int sRow = 0;
        int eRow = matrix.length - 1;

        int col = matrix[0].length - 1;
        int cMid = col / 2;

        if (matrix.length == 1) {
            int inFirstColFind = binarySearch(matrix[0], target, 0, col);

            return new int[] { 0, inFirstColFind };
        }

        while (sRow < eRow - 1) {
            int rMid = sRow + (eRow - sRow) / 2;

            if (target == matrix[rMid][cMid]) {
                return new int[] { rMid, cMid };
            }

            if (target < matrix[rMid][cMid]) {
                eRow = rMid;
            } else {
                sRow = rMid;
            }
        }

        int firstRow = binarySearch(matrix[sRow], target, 0, col);
        if (firstRow != -1) {
            return new int[] { sRow, firstRow };
        }

        int secondRow = binarySearch(matrix[eRow], target, 0, col);
        if (secondRow != -1) {
            return new int[] { eRow, secondRow };
        }

        return new int[] { -1, -1 };
    }

    static int binarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else if (arr[mid] < target) {
                start = mid + 1;
            }
        }
        return -1;
    }

}
