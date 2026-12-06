package Striver.Hashing;

import java.util.Arrays;

public class Theory {
    public static int[] numericHashing(int[] arr){
        int[] hash = new int[13];
        for (int i =0;i<arr.length;i++){
            hash[arr[i]]++;
        }
        System.out.println("3 times" + hash[3]);
        return hash;
    }
    public static int[] characterHashing(String str){
        int[] hash = new int[256];
        for (int i=0;i< str.length();i++){
            char s = str.charAt(i);
            hash[s]++;
        }
        System.out.println(hash['b']);
        return hash;
    }
    static void main() {
        int[] arr = {1,2,3,1,2,3,2,2,2,3,1,12};
        char[] arr1 = {'a','a','b'};
        String str = "Mahendra";
        System.out.println(Arrays.toString(numericHashing(arr)));
        System.out.println(Arrays.toString(characterHashing(str)));
    }
}
