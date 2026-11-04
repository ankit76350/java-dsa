package linearsearch;

import java.util.Arrays;

public class SearchInString {
    public static void main(String[] args) {

        String str = "Ankit";
        char target  = 'd';

        System.out.println(Arrays.toString(str.toCharArray()));
        System.out.println(searchInString1(str , target));
        System.out.println(searchInString2(str , target));
        
    }

    static char searchInString1(String str ,char target){
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                return str.charAt(i);
            }
        }
        return '0';
    }

    static boolean searchInString2(String str ,char target){
        for (char element : str.toCharArray()) {
            if (element == target) {
                return true;
            }
        }
        return false;
    }


}
