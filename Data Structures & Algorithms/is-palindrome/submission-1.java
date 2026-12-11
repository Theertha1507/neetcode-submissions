class Solution {
    public boolean isPalindrome(String s) {
        if(s.isEmpty()){
            return true;
        }
        int start =0;
        int end = s.length()-1;
        while(start<=end){
            char currStart = s.charAt(start);
            char currEnd=s.charAt(end);
            if(!Character.isLetterOrDigit(currStart)){
                start++;
                continue;
            }
            if(!Character.isLetterOrDigit(currEnd)){
                end--;
                continue;
            }
            if(Character.toLowerCase(currStart)!=Character.toLowerCase(currEnd)){
                return false;
            }
            start++;
            end--;

        }
        return true;
    }
}