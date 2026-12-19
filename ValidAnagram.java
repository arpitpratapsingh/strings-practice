public class ValidAnagram {
    static boolean checkAnagram(String str1, String str2){
        if(str1.length() != str2.length()){
            return false;
        }
        int[] freq = new int[26];
        for(int i = 0; i < str1.length(); i++){
            freq[str1.charAt(i)-'a']++;
            freq[str2.charAt(i)-'a']--;
        }
        for(int i = 0; i < 26; i++){
            if(freq[i] != 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        boolean isAnagram = checkAnagram(str1, str2);
        if(isAnagram)
            System.out.println(str1+" and "+str2+" are valid anagram");
        else
            System.out.println(str1+" and "+str2+" are not valid anagram");
    }
}