package linearsearch;

class Main {
    public static void main(String[] args) {
        int[] arr = {12,45,23,56,89,10,34,67};

        int target = 10;
        int ans = linearsearch1(arr,target);
        int ans2 = linearsearch2(arr,target);
        System.out.println(ans);
        System.out.println(arr[ans]);
        System.out.println(ans2);
    }


    static int linearsearch1(int[] arr ,int target){

        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                return i;
            }
        }

        return -1;
    }


    
    static int linearsearch2(int[] arr ,int target){

        for (int  element :arr) {
            if (target == element) {
                return element;
            }
        }

        return Integer.MIN_VALUE;
    }



}
