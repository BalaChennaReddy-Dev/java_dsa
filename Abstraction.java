
abstract class ATM{
    abstract void withdraw();
    void checkbalance(){
        System.out.println("balance remaining is:");
    }
}
public class Abstraction extends ATM{
    public static void main(String[] args){
        Abstraction a=new Abstraction();
        a.withdraw();
        a.checkbalance();


    }
    void withdraw(){
        System.out.println("withdraw method");
    }
}