package linearsearch;

class SearchInRange {
    public static void main(String[] args) {
        int[] arr = { 12, 45, 67, 89, 13, 43, 78, 1, 34 };
        int target = 89;

        int start= 2;
        int end = 5;

        System.out.println(findInRange(arr, target, start, end));
        System.out.println(arr[findInRange(arr, target, start, end)]);
    }

    static int findInRange(int[] arr1, int target, int start, int  end) {
        for (int i = start; i <= end; i++) {
            if (target == arr1[i]) {
                return i;
            }
        }
        return -1;
    }
}
