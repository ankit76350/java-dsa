package binarysearch;

class BinarySearch {
    public static void main(String[] args) {
        int[] arr ={-18, -12, -4,0,2,3,4,15,16,18,22,45,89};
        // binarySearch(arr, 22);
        System.out.println( binarySearch(arr, 22));

    }
    

    static int binarySearch(int[] arr, int target){
        int start =0;
        int end = arr.length -1;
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
