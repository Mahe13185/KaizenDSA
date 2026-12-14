package NeetCode150.arraysAndHashing;

import java.util.ArrayList;
import java.util.List;

public class EncodeAndDecode {
    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String str : strs){
            sb.append(str.length());
            sb.append('#');
            sb.append(str);
        }
        return sb.toString();
    }
    public static List<String> decode(String str) {
        ArrayList<String> al = new ArrayList<>();
        int i =0;
        while (i<str.length()){
            int j = i;
            while(str.charAt(j) != '#')
                j++;
            int length = Integer.parseInt(str.substring(i,j));
            String word = str.substring(j+1,j+1+length);
            al.add(word);
            i= j+1+length;
        }
        return al;
    }

    static void main() {
        ArrayList<String> strs = new ArrayList<>();

        strs.add("Hello");
        strs.add("World");

        String encoded_string = encode(strs);

        System.out.println("Encoded: " + encoded_string);

        List<String> decoded_strs = decode(encoded_string);

        System.out.println("Decoded: " + decoded_strs);



    }
}
