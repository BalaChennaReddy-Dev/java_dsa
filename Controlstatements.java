import java.util.Scanner;

class Controlstatements{
    void isValid(int age){
        if(age>=18){
            System.out.println("the person is eligible to vote");
        }
        else{
            
        }

    }
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("enter the person age");
        int n=s.nextInt();
        Controlstatements c=new Controlstatements();
        c.isValid(n);
        s.close();
    }
}