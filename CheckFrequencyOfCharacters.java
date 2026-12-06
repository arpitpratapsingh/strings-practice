class CheckFrequencyOfCharacters{
    public static void main(String[] args) {
        String str = "aaabbbcdd ca d b";
        char[] arr = str.toLowerCase().toCharArray();
        boolean vis[] = new boolean[arr.length];
        for(int i = 0; i < arr.length; i++){
            int count = 1;
            if(vis[i]==false && Character.isLetter(arr[i])){
                for(int j = i+1; j < arr.length; j++){
                    if(arr[i] == arr[j]){
                        count++;
                        vis[j] = true;
                    }
                }
                System.out.println("The frequency of "+arr[i]+" is "+count);
            }
        }
    }
}