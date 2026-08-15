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

            if (!s_hashmap.containsKey(s_char)) {
                s_hashmap.put(s_char, 1);
            } else {
                num = s_hashmap.get(s_char);
                new_num = num + 1;
                s_hashmap.put(s_char, new_num);
            }

            if (!t_hashmap.containsKey(t_char)) {
                t_hashmap.put(t_char, 1);
            } else {
                num = t_hashmap.get(t_char);
                new_num = num + 1;
                t_hashmap.put(t_char, new_num);
            }
        }
        
        boolean isEqual = s_hashmap.equals(t_hashmap);

        return isEqual;
    }
    }
}
