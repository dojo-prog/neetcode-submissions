class Solution {

    public String encode(List<String> strs) {
        if (strs.size() == 0) return "";

        List<Integer> sizes = new ArrayList<>();
        for (String str : strs) {
            sizes.add(str.length());
        }

        StringBuilder encoded = new StringBuilder();

        for (int size : sizes) {
            encoded.append(size).append(',');
        } 
        encoded.append('#');

        for (String str : strs) {
            encoded.append(str);
        }

        return encoded.toString(); 
    }

    public List<String> decode(String str) {
        if (str.length() == 0) return new ArrayList<>();

        List<Integer> sizes = new ArrayList<>();

        int i = 0; 
        while (str.charAt(i) != '#') {
            StringBuilder cur = new StringBuilder();
            
            while (str.charAt(i) != ',') {
                cur.append(str.charAt(i));
                i++;
            }
            sizes.add(Integer.parseInt(cur.toString()));
            i++;
        }
        i++;

        List<String> decoded = new ArrayList<>();

        for (int size : sizes) {
            decoded.add(str.substring(i, i + size));
            i += size; 
        } 

        return decoded; 
    }
}
