class Solution {

    public String encode(List<String> strs) {
        if (strs.size() == 0) return "";

        List<Integer> sizes = new ArrayList<>();
        for (String str : strs) {
            sizes.add(str.length()); 
        }

        String encoded = ""; 
        for (int i = 0; i < sizes.size(); i++) {
            encoded += sizes.get(i) + ",";
        }
        encoded += "#";

        for (String str : strs) {
            encoded += str;
        }

        return encoded;
    }

    public List<String> decode(String str) {
        if (str.length() == 0) return new ArrayList<>();

        List<String> res = new ArrayList<>();
        List<Integer> sizes = new ArrayList<>();

        int i = 0; 

        while (str.charAt(i) != '#') {
            String cur = "";
            while (str.charAt(i) != ',') {
                cur += str.charAt(i);
                i++;
            }
            sizes.add(Integer.parseInt(cur.toString()));
            i++;
        }
        i++;

        for (int size : sizes) {
            res.add(str.substring(i, i + size));
            i += size; 
        }

        return res;
    }
}
