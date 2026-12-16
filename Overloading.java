import java.util.*;

public class Overloading {
  int add(int a,int b){
    return a+b;
  }
  int add(int a,int b,int c){
    return a+b+c;
  }
    public static void main(String[] args) {
      System.out.println("Hello, World!");
      Overloading m=new Overloading();
      System.out.println(m.add(12,23));
      System.out.println(m.add(12,123,32));
    }
}