public class ReverseAStringUsingStringBuilder{
    public static void main(String[] args) {
        String str = "Arpit"; 
        StringBuilder reverseString = new StringBuilder(str);
        reverseString = reverseString.reverse();
        System.out.println(reverseString);
    }
}