public class C_2_ValidPalindrome {
    class Solution {
        public boolean isPalindrome(String s) {
            int i = 0,j=s.length()-1;
            while(i<j){
                if(!isAlphaNum(s.charAt(i))) i++;
                else if(!isAlphaNum(s.charAt(j))) j--;
                else{
                    if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))) return false;
                    i++;
                    j--;
                }
            }
            return true;
        }

        public boolean isAlphaNum(char c){
            return (c >='A' && c <='Z') ||
                    (c >='a' && c <='z') ||
                    (c >='0' && c <='9');
        }
    }
}
