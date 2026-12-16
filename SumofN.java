import java.util.*;
class SumofN{
    public  int sumOfNumber(int n){
        return (n*(n+1))/2;
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        SumofN obj=new SumofN();
        int n;
        System.out.println("enter a number");
        n=s.nextInt();
        System.out.println("the sum upto "+n+" is: "+obj.sumOfNumber(n));
        s.close();
    }
}