package binarysearchinterviewquestions;

class Floor {
      public static void main(String[] args) {
        int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
        int target = 10;
        System.out.println(floorOfNumber(arr, target));
    }

    static int floorOfNumber(int[] arr, int target) {
        // if (arr[arr.length - 1] < target) {
        //     return -1;
        // }
        int start = 0;
        int end = arr.length - 1;
        boolean isAsc = arr[0] < arr[arr.length - 1];

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (isAsc) {
                if (arr[mid] < target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            } else {
                if (arr[mid] > target) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }

        }

        return end;
    }
}
