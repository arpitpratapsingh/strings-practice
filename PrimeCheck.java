class PrimeCheck{
    public static boolean checkPrime(int num){
        if(num<2){
            return false;
        }
        for(int i = 2; i <= Math.sqrt(num); i++){
            if(num%i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int num = 4;
        if(checkPrime(num)){
            System.out.println(num+" is prime number");
        }else{
            System.out.println(num+" is not a prime number");
        }
    }
}