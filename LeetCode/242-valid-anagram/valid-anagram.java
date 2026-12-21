class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i) - 'a']++;
            arr[t.charAt(i) - 'a']--;
        }
        for(int count : arr){
            if(count != 0)
                return false;
        }
        return true;


        // char[] str = s.toCharArray();
        // char[] str2 = t.toCharArray();

        // Arrays.sort(str);
        // Arrays.sort(str2);

        // if(str.equals(str2)) return true;

        // return Arrays.equals(str,str2);

        // if(s.length() != t.length()) return false;
        // HashMap<Character,Integer> seen = new HashMap<>();

        // for(char ch : s.toCharArray()){
        //     seen.put(ch,seen.getOrDefault(ch,0)+1);
        // }
        // for(char ch : t.toCharArray()){
        //     seen.put(ch,seen.getOrDefault(ch,0) -1 );
        // }

        // for(int value : seen.values()){
        //     if(value != 0) return false;
        // }
        // return true;

        
    }
}