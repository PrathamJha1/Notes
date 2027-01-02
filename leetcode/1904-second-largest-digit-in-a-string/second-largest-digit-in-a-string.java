class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int largest = -1;
        int second = -1;
        int [] freq = new int[10];
        Boolean flag = false;
        for(int i = 0; i < n; i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int num = c - '0';
                freq[num] += 1;
            }
        }
       
        for (int i = 9;i >= 0; i--){
            if(flag && freq[i] > 0){
                return i;
            }
            else if(freq[i] > 0){
                flag = true;
            }
        }
        return -1;
    }
}