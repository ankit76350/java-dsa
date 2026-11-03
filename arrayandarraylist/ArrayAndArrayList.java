package arrayandarraylist;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * ArrayAndArrayList
 */
class ArrayAndArrayList {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int index = 0; index < 3; index++) {
            list.add(new ArrayList<Integer>());
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
            int num = sc.nextInt();
            list.get(i).add(num);
        }
        }

        System.out.println(list);

    }
}