class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length()!=t.length()){
            return false;
        }
        char ssort [] =s.toCharArray();// changing to mutable char array
        char tsort [] = t.toCharArray();
        Arrays.sort(ssort);
        Arrays.sort(tsort);
        return Arrays.equals(ssort,tsort);

        

    }
}
