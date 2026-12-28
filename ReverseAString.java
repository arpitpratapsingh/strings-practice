public class ReverseAString {
    public static String reverse(char[] arr){
        int left = 0, right = arr.length-1;
        while(left<=right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++; right--;
        }
        return new String(arr);
    }
    public static void main(String[] args) {
        String str = "Arpit";
        char[] arr = str.toCharArray();
        String reversedString = reverse(arr);
        System.out.println(reversedString);

    }
}