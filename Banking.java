import java.util.Scanner;

class Banking{
static float amount=2000;
public void deposit(float amt){
    amount+=amt;
    System.out.print("amount deposited successfully  \navailable balance is: "+amount);
    System.out.println();
}
public void withdraw(float amt){
    amount-=amt;
    System.out.print("amount withdrawed successfully \navailable balance is: "+amount);
    System.out.println();

}
public void balanceEnquiry(){
    System.out.println("the available balance is: "+amount);

}
public static void main(String[] args){
    Banking b=new Banking();
    float amt;
    Scanner s=new Scanner(System.in);
    
    while(true){
        System.out.println("1.deposit\n2.withdraw\n3.balanceEnquiry\n4.exit");
        int choice=s.nextInt();
        if(choice!=4){
            switch (choice) {
                case 1:
                    System.out.print("enter amount to deposit: ");
                        amt=s.nextFloat();
                    b.deposit(amt);
                    break;
                case 2:
                    System.out.print("enter amount to withdraw: ");
                    amt=s.nextFloat();
                    if(Banking.amount<=amt){
                        System.out.println("insufficeient balance");
                    }
                    else{
                        b.withdraw(amt);
                    }
                    break;
                case 3:
                    b.balanceEnquiry();
                    break;
                
            
                default:

                    break;
            }
        }
        else if(choice==4){
            System.out.println("visit again!!!!!!");
            break;
        }
        else{
            System.out.println("invalid choice");
        }
    }
    s.close();
}
}