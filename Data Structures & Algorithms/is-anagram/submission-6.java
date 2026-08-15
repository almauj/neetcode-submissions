class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> s_hashmap = new HashMap<>();
        Map<Character, Integer> t_hashmap = new HashMap<>();


    if (s.length() != t.length()) {
        return false;
    } 

    else if (s == t) {
        return true;
    } 
    
    else {
        int num;
        int new_num; 

        for (int i = 0 ; i < s.length() ; i++) {
            Character s_char = s.charAt(i);
            Character t_char = t.charAt(i);

            s_hashmap.merge(s_char, 1, Integer::sum);
            t_hashmap.merge(t_char, 1, Integer::sum);
        }
        
        boolean isEqual = s_hashmap.equals(t_hashmap);

        return isEqual;
    }
    }

}
