class Exceptions{
    public static void main(String args[]){
        try{
            int a=10,b=0;
            System.out.println(a/b);
        }catch(ArithmeticException e){
            System.out.println("cant divisible by zero!!!!!!!!");

        }
        finally{
            System.out.println("program terminated");
        }
    }
}