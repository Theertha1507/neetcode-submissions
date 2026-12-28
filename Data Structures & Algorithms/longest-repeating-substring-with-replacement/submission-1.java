class Solution {
    public int characterReplacement(String s, int k) {
        int valid=0;
        int maxfreq=0;
        int right=0;
        int left=0;

        HashMap<Character,Integer>map = new HashMap<>();
        while(right<s.length()){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            maxfreq=Math.max(maxfreq,map.get(s.charAt(right)));

            if((right-left+1)-maxfreq>k){
                char ch = s.charAt(left);
                map.put(ch,map.get(ch)-1); //map.get('A') - 1
                                         //3 - 1 = 2
                left ++;

            }
        valid = Math.max(valid,right-left+1);
        right++;
        }

    return valid;
    }
}
