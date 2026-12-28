// two strings are anagrams if they contain same number of respective characters despite of order
public class CheckAnagram {
    static char[] sort(char[] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = i+1; j < arr.length; j++){
                if(arr[i] > arr[j]){
                    char temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr;
    }
    static boolean isAnagram(char[] arr1, char[] arr2){
        if(arr1.length != arr2.length){
            return false;
        }
        return new String(sort(arr1)).equals(new String(sort(arr2)));
    }
    public static void main(String[] args) {
        String s1 = "silent";
        String s2 = "listen";

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        if(isAnagram(arr1, arr2)){
            System.out.println("Given strings are anagram");
        }else{
            System.out.println("Not an anagram");
        }
    }
}
