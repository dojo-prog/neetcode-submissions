class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        
        String[] sarray = new String[s.length()];
        String[] tarray = new String[t.length()];

        for (int i = 0; i < s.length(); i++) {
            sarray[i] = String.valueOf(s.charAt(i));
            tarray[i] = String.valueOf(t.charAt(i));
        }
        
        Arrays.sort(sarray);
        Arrays.sort(tarray);

        s = String.join("", sarray);
        t = String.join("", tarray);

        return Arrays.equals(sarray, tarray);
    }
}
