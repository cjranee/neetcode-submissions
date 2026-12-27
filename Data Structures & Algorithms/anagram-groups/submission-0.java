class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        char[] arr;
        String[] strs1 = new String[strs.length];
        int right = strs.length - 1;
        List<List<String>> result = new ArrayList<>();
        HashSet<String> seen = new HashSet<>();

        for(int i = 0; i < strs.length; i++){
            arr = strs[i].toCharArray();
            Arrays.sort(arr);
            strs1[i] = new String(arr);
        }

        for(int left = 0; left < strs.length; left++){
            List<String> group = new ArrayList<>();
            if(seen.contains(strs1[left])){
                continue;
            }
            group.add(strs[left]);
            while(left < right){
                if(strs1[left].equals(strs1[right])){
                    group.add(strs[right]);
                }
                right--;
            }
            right = strs.length - 1;
            seen.add(strs1[left]);
            result.add(group);
        }
        return result;
    }
}
