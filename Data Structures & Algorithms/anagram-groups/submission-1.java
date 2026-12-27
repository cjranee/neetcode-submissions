class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> results = new HashMap<>();

        for(String str : strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String str1 = new String(arr);

                results.computeIfAbsent(str1, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(results.values());
    }
}