class First{
        void display(){
            System.out.println("first class");
        }
    }
    class Second extends First{
       
        void display(){
            super.display();
            System.out.println("second class");
        }
    }
class Overriding{
    
    public static void main(String[] args){
        Second f=new Second();
        f.display();

    }
}