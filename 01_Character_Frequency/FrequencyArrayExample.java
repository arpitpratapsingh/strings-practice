public class FrequencyArrayExample {
    public static void main(String[] args) {
        int[] arr = {2,3,2,5,3,2};
        // step 1: find max
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        int[] freq = new int[max+1];
        for(int i = 0; i < freq.length; i++){
            freq[arr[i]]++;
        }
        for(int i = 0; i < freq.length; i++){
            if(freq[i]>0){
                System.out.println("Frequency of "+i+" is "+freq[i]);
            }
        }
    }
}