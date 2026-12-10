public class ValidPalindrome {
    static boolean checkPalindrome(String str){
        StringBuilder sb = new StringBuilder(str);
        int left = 0, right = sb.length()-1;
        while(left<=right){
            if(sb.charAt(left) != sb.charAt(right)){
                return false;
            }
            left++; right--;
        }
        return true;
    }
    public static void main(String[] args) {
        String str = "A man, a plan, a canal: Panama";
        str = str.trim().toLowerCase().replaceAll("[^a-zA-Z]", "");
        System.out.println(str);
        boolean isValidPalindrome = checkPalindrome(str);
        if(isValidPalindrome){
            System.out.println(str+" is a valid palindrome");
        }else
            System.out.println(str+" is not a valid palindrome");
    }
}