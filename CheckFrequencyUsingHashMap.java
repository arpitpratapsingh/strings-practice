import java.util.HashMap;

public class CheckFrequencyUsingHashMap {
    public static void main(String[] args) {
        String str = "ab cac abab";
        char[] arr = str.toLowerCase().toCharArray();
        
        HashMap<Character, Integer> hm = new HashMap<>(arr);
        
    }
}