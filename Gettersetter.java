class Example{
private int a=45;
int getter(){
    return a;
}
}
class Gettersetter{
    private int n=34;
    public static void main(String[] args){
        Gettersetter g=new Gettersetter();
        System.out.println(g.n);;
        Example e=new Example();
        System.out.println(e.getter());
    }
}