//rock paper scissors
import java.util.Scanner;
class RPS{

    void checkResult(String a,String b){
        if(a.equals(b)){
            System.out.println("game is tie!!!");
        }
        else if((a.equals("rock") && b.equals("paper"))
                || (a.equals("paper") && b.equals("scissors"))
                || (a.equals("scissors") && b.equals("rock"))){
            System.out.println("player B won!!");
        }
        else {
            System.out.println("player A won!!");
        }

    }
    public static void main(String[] args){
        RPS r=new RPS();
        Scanner s=new Scanner(System.in);
        String p1,p2;
        System.out.println("enter the choices for both player A and player B: ");
        p1=s.next().toLowerCase();
        p2=s.next().toLowerCase();
        System.out.println("player A choice is: "+p1);
        System.out.println("player B choice is: "+p2);
        r.checkResult(p1, p2);
        s.close();
    }
}