class Parent{
    void parent(){
        System.out.println("this is parent class");
    }
}
class Child extends Parent{
    void child(){
        System.out.println("this is child class");
    }
}
class Inheritance{
    public static void main(String[] args){
        Child c=new Child();
        c.child();
        c.parent();
    }
}