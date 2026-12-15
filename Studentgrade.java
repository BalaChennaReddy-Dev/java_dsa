import java.util.Scanner;

class Studentgrade{
    void gradeEvaluate(int marks){
        if(marks>90){
            System.out.println("O grade");
        }
        else if(marks>80 && marks<91){
            System.out.println("A grade");
        }
        else if(marks>70 && marks<81){
            System.out.println("B grade");
        }
        else if(marks>60 && marks<71){
            System.out.println("C grade");
        }
        else{
            System.out.println("F grade");
        }
    }
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("enter the student marks: ");
        int n=s.nextInt();
        Studentgrade sg=new Studentgrade();
        sg.gradeEvaluate(n);
        s.close();

    }
}