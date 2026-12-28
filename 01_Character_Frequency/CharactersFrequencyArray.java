public class CharactersFrequencyArray {
    public static void main(String[] args) {
        char[] arr = {'a','b','a','c','d'};
        char[] freq = new char[26];
        for(int i = 0; i < arr.length; i++){
            freq[arr[i]]++;
        }
    }
}