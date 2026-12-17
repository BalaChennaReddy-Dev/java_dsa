import java.util.LinkedList;

class Linkedlist{
    public static void main(String[] args){
        LinkedList<Integer> l=new LinkedList<>();
        l.add(12);
        l.add(20);
        l.add(10);
        System.out.println(l);
        l.remove();
        System.out.println(l);
        l.addFirst(40);
        l.addLast(88);
        System.out.println(l);
    }
}