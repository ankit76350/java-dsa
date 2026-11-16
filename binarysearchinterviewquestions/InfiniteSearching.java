package binarysearchinterviewquestions;

class InfiniteSearching {
    public static void main(String[] args) {
        int arr[] = { 3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170 };
        int target = 10000;
        System.out.println("FoundIndex " + ans(arr, target));
    }

    static int ans(int[] arr, int target) {
        int start = 0;
        int end = 1;
        while (arr[end] < target && arr.length <= end) {
            int temp = end;
            end = end + (end-start +1)*2;
            start = temp +1;
        }

        return binerySearching(arr, target, start, end);
    }

    static int binerySearching(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end-start)/2;
            if (arr[mid] == target) {
                return mid;
            }else if (target < arr[mid] ) {
                end = mid -1;
            }else if ( arr[mid] < target ) {
                start = mid +1;
            }
        }
        return -1;
    }
}
