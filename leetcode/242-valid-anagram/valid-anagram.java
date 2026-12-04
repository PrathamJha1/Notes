class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();
        HashMap<Character,Integer> mp = new HashMap<>();
        if(n == m){
            for(int i = 0; i < n; i++){
                char c = s.charAt(i);
                mp.put(c,mp.getOrDefault(c,0) + 1);
            }
            for(int i = 0; i < m; i++){
                char c = t.charAt(i);
                if(mp.getOrDefault(c, 0) != 0){
                    mp.put(c,mp.getOrDefault(c,0) - 1);
                }
                else{
                    return false;
                }
            }

            for(Map.Entry<Character,Integer>e: mp.entrySet()){
                char key = e.getKey();
                int val = e.getValue();
                if(val != 0){
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}