public class FirstUniqueCharacterInAString {
    static char findFirstNonRepeatedCharacter(String str){
        int[] freq = new int[26];
        for(int i = 0; i < str.length(); i++){
            freq[str.charAt(i)]++;
        }
        for(int i = 0; i < freq.length; i++){
            if(freq[i] == 1){
                return (char)('a'+i);
            }
        }
        return ' ';
    }
    public static void main(String[] args) {
        String str = "programming";
        char ch = findFirstNonRepeatedCharacter(str);
        System.out.println(ch+" is the first non repeated character");
    }
}