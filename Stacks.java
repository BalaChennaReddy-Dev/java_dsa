import java.util.Stack;
import java.util.Vector;

class Stacks{
    public static void main(String[] args){
        Stack<Integer> s=new Stack<>();
        s.add(12);
        s.add(20);
        s.add(10);
        s.add(40);
        System.out.println(s);
        System.out.println(s.size());
        s.remove(0);
        System.out.println(s);
        System.out.println(s.get(2));
    }
}