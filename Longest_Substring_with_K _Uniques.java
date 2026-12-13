/*You are given a string s consisting only lowercase alphabets and an integer k. Your task is to find the length of the longest substring that contains exactly k distinct characters.
Note : If no such substring exists, return -1. 

Examples:

Input: s = "aabacbebebe", k = 3
Output: 7
Explanation: The longest substring with exactly 3 distinct characters is "cbebebe", which includes 'c', 'b', and 'e'.
*/

class Solution {
    public int longestKSubstr(String s, int k) {
        // code here
        int low = 0;
        
        int res = -1;
        
        HashMap<Character,Integer> map = new HashMap<>();
        
        for(int high=0; high<s.length(); high++){
            
            char ch = s.charAt(high);
            
            map.put(ch, map.getOrDefault(ch,0)+1);
            
            while(map.size() > k){
                map.put(s.charAt(low),map.get(s.charAt(low))-1);
                
                if(map.get(s.charAt(low))==0){
                    map.remove(s.charAt(low));
                }
                
                low++;
            }
            
            if(map.size() == k){
                int len = high - low+1;
                res = Math.max(res,len);
            }
        }
        
        return res;
    }
}
