public class CountDigit {
    public static void main(String args[]){
        int n=48793,count=0;
        while(n>0){
            count++;
            n/=10;
        }
        System.out.println(count);

    }
    
}
