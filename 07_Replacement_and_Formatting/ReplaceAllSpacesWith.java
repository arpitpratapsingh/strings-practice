public class ReplaceAllSpacesWith {
    public static void main(String[] args) {
        String str = "I love my India";
        StringBuilder sb = new StringBuilder(str);
        int pointer = 0;
        while(pointer<sb.length()){
            if(sb.charAt(pointer) == ' '){
                sb.setCharAt(pointer, '0');
            }
            pointer++;
        }
        System.out.println(sb);
    }
}