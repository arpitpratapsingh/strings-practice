// the middle element is not getting toggled so i need to handle that case that
public class ToggleEachLetters {
    public static void main(String[] args) {
        String str = "aBcDeF";
        char[] arr = str.toCharArray();
        int left = 0, right = arr.length-1;
        while(left<=right){
            if(Character.isUpperCase(arr[left])){
                arr[left] = Character.toLowerCase(arr[left]);
                left++;
            }else if(Character.isLowerCase(arr[left])){
                arr[left] = Character.toUpperCase(arr[left]);
                left++;
            }else{
                left++;
            }
            if(Character.isUpperCase(arr[right])){
                arr[right] = Character.toLowerCase(arr[right]);
                right--;
            }else if(Character.isLowerCase(arr[right])){
                arr[right] = Character.toUpperCase(arr[right]);
                right--;
            }else{
                right--;
            }
        }
        for (char c : arr) {
            System.out.print(c+" ");
        }
    }
}