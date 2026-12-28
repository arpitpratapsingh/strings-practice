public class FirstUniqueCharacterInAString {
    static int findFirstNonRepeatedCharacter(String str){
        int[] freq = new int[26];
        for(int i = 0; i < str.length(); i++){
            freq[str.charAt(i) -'a']++;
        }
        for(int i = 0; i < str.length(); i++){
            if(freq[str.charAt(i)-'a'] ==1 ){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        String str = "leetcode";
        int value = findFirstNonRepeatedCharacter(str);
        if(value == -1)
            System.out.println("No unique character exist");
        else
            System.out.println((char)('a'+value)+" is our first unique character in string "+str);
    }
}