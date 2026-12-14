class Method{
    int a=10;
    char c='c';
    public void display(){
        System.out.println("integer value: "+a);
        System.out.println("Char value: "+c);
    }
    public static void main(String[] args){
        Method m=new Method();
        m.display();
    }
}