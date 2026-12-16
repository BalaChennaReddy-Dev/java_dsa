class Largestofthree{
    public static void main(String[] args){
        int a=34,b=45,c=65;
        System.out.println("the three numbers are:");
        System.out.println(a+" "+b+" "+c);
        if(a>b&&a>c){
            System.out.println("the largest from three numbers are: "+a); 
        }
        else if(b>c){
            System.out.println("the largest from three numbers are: "+b);
        }
        else{
            System.out.println("the largest from the three numbers are: "+c);
        }
    }
}