public class CountVowelsAndConsonats{
    public static void main(String[] args) {
        String str = "I love Java";
        int vowels = 0;
        int consonants = 0;

        str = str.toLowerCase();

        for(int i = 0; i < str.length(); i++){

            char c = str.charAt(i);

            if(Character.isLetter(c)){
                if("aeiou".indexOf(c) != -1){
                    vowels++;
                }else{
                    consonants++;
                }
            }
        }
        System.out.println("vovels: "+vowels);
        System.out.println("consonants: "+consonants);
    }
}