package Striver.Hashing;

import java.util.Arrays;
import java.util.HashMap;

public class ValidAnagram {
    static boolean solutionByArraysFunctions(String str, String str2){
        char[] l1 = str.toCharArray();
        char[] l2 = str2.toCharArray();

        Arrays.sort(l1);
        Arrays.sort(l2);

        return Arrays.equals(l1,l2);
    }
    static boolean solutionByHahmap(String str, String str1){
        if (str1.length() != str.length()) return false;

        HashMap<Character,Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch , 0) + 1);
        }
        for (char ch : str1.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0) - 1);
        }
        for (int value : map.values()){
            if(value != 0) return false;
        }
        return  true;

    }

    static void main() {
        String str = "anagram";
        String str1 = "nagaram";

        System.out.println(solutionByHahmap(str,str1));
        System.out.println(solutionByArraysFunctions(str,str1));

    }
}
