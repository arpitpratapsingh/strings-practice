public class FindFirstRepeatedCharacter {
    public static void main(String[] args) {
        String str = "abc x b ccc d e";
        char[] arr = str.toLowerCase().toCharArray();
        boolean vis[] = new boolean[arr.length];
        boolean isRepeated = false;
        for(int i = 0; i < arr.length; i++){
            if(vis[i] == false && Character.isLetter(arr[i])){
                for(int j = i+1; j < arr.length; j++){
                    if(arr[i] == arr[j]){
                        isRepeated = true;
                        break;
                    }
                }
            }
            if(isRepeated){
                System.out.println(arr[i]+" is the first repeated character ");
                break;
            }
        }
        if(!isRepeated){
            System.out.println("There are no duplicated characters in the given string");
        }
    }
}