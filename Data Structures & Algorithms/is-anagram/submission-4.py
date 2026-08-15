class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        """ Given two strings, s and t, return true if the 
            two strings are anagrams of each other.
        """
        if len(s) != len(t):
            return False
        else:
            s_table = {}
            t_table = {}
            for i in range(0, len(s)):
                s_char = s[i]
                t_char = t[i]

                if s_char not in s_table:
                    s_table[s_char] = 1
                else:
                    num = s_table[s_char]
                    new_num = num + 1
                    s_table[s_char] = new_num
                
                if t_char not in t_table:
                    t_table[t_char] = 1
                else:
                    num = t_table[t_char]
                    new_num = num + 1
                    t_table[t_char] = new_num

            if dict(sorted(s_table.items())) == dict(sorted(t_table.items())):
                return True
            else: 
                return False
