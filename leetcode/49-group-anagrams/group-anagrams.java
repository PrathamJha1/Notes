class Solution {
    public String getString(String s) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> mp = new HashMap<>();
        List<List<String>> ans = new ArrayList<>(); // Fix 1

        for (String s : strs) {
            String sorted = getString(s);
            if (mp.containsKey(sorted)) { // Fix 2
                mp.get(sorted).add(s);    // Fix 3
            } else {
                ArrayList<String> list = new ArrayList<>(); // Fix 4
                list.add(s);
                mp.put(sorted, list);
            }
        }

        for (Map.Entry<String, ArrayList<String>> e : mp.entrySet()) { // Fix 5
            List<String> val = e.getValue();
            ans.add(val);
        }

        return ans;
    }
}
