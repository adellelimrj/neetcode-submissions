class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String newS = "";
        for (Character c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                newS += c.toString();
            }
        }

        int left = 0;
        int right = newS.length()-1;

        while(left<right){
            if(newS.charAt(left) != (newS.charAt(right))){
                return false;
            }

            left++;
            right--;
        }
        return true;
    }
}
