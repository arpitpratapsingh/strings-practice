public class CountWords {
    public static void main(String[] args) {
        String str = "I Love My India";
        String trimmed = str.trim();
        if(trimmed.isEmpty()){
            System.out.println("String is an empty string");
        }else{
            String[] arr = str.trim().split("\\s+");
            System.out.println("Total words are : "+arr.length);
        }
    }
}