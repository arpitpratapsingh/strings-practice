public class FindFirstNonRepeatedCharacter {
    public static void main(String[] args) {
        String str = "xaaabbbmcdd ca d b";
        char[] arr = str.toLowerCase().toCharArray();
        boolean[] vis = new boolean[arr.length];
        int count;
        boolean isFound = false;
        for(int i = 0; i < arr.length; i++){
            if(vis[i] == false && Character.isLetter(arr[i])){
                count = 1;
                for(int j = i+1; j < arr.length; j++){
                    if(arr[i] == arr[j]){
                        count++;
                        vis[j] = true;
                    }
                }
                if(count == 1){
                    isFound = true;
                    System.out.println("The first non repeated element is : "+arr[i]);
                    break;
                }
            }
        }
        if(!isFound){
            System.out.println("There is no unique character exist in this string");
        }
    }
}