import java.util.HashMap;

public class CheckFrequencyUsingHashMap {
    public static void main(String[] args) {
        String str = "ab cac abab";
        char[] arr = str.toLowerCase().toCharArray();

        HashMap<Character, Integer> hm = new HashMap<>();
        for (char ch : arr) {
            if (Character.isLetter(ch)) {
                hm.put(ch, hm.getOrDefault(ch, 0) + 1);
            }
        }
        System.out.println(hm);
    }
}
