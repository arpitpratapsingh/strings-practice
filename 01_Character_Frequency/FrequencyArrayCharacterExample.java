public class FrequencyArrayCharacterExample {
    public static void main(String[] args) {
        String str = "programming";
        int[] freq = new int[26];
        //1. count characters
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            freq[ch-'a']++;
        }
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                char ch = (char)(i+'a');
               System.out.println(ch+ " appears "+freq[i]+" times");
            }
        }
    }
}