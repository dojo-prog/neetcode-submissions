class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> res = new HashMap<>();

        for (String str : strs) {
            char[] array = str.toCharArray();
            Arrays.sort(array);
            String sorted = new String(array);

            res.putIfAbsent(sorted, new ArrayList<>());
            res.get(sorted).add(str);
        }

        return new ArrayList<>(res.values());
    }
}
