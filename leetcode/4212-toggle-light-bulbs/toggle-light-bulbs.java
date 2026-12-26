class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] freq = new int[101];
        List<Integer> ans = new LinkedList<>();
        for(int i = 0; i < bulbs.size();i++){
            freq[bulbs.get(i)] += 1;
        }
        for(int i = 0 ; i < 101; i++){
            if(freq[i] % 2 == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}