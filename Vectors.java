import java.util.Vector;

class Vectors{
    public static void main(String[] args){
        Vector<Integer> v=new Vector<>();
        v.add(12);
        v.add(20);
        v.add(10);
        System.out.println(v);
        v.remove(0);
        System.out.println(v);
    }
}