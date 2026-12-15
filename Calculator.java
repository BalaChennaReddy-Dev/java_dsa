import java.util.Scanner;

class Calculator{
    public float addition(float a,float b){
        return a+b;
    }
    public float subtract(float a,float b){
        return a-b;
    }
    public float multiply(float a,float b){
        return a*b;
    }
    public float division(float a,float b){
        if(b==0){
            System.out.println("can't divide by zero");
        }
        return a/b;
    }
    public static void main(String args[]){
    int n;
    float a,b;
    Scanner s=new Scanner(System.in);

    Calculator c=new Calculator();
    System.out.print("1.add\n2.subtract\n3.multiply\n4.division\nchoose an option: \n"); 
    n=s.nextInt();
    System.out.println("enter a,b values");
            a=s.nextFloat();
            b=s.nextFloat();
    switch (n) {
        case 1:
           System.out.println(c.addition(a,b));
            break;
        case 2:
            System.out.println(c.subtract(a,b));
            break;
        case 3:
           System.out.println(c.multiply(a,b));
            break;
        case 4:
           System.out.println(c.division(a,b));
            break;
     
        default:
            break;
     }  
         s.close();
    }

}