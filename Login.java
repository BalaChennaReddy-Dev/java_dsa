import java.util.Scanner;

class Login{
    public void isLogin(String username, String password){
        if(username.equals("admin")&&password.equals("1234")){
            System.out.print("---welcome back---\n permission granted\n");
        }
        else{
            System.out.println("---access denied---\n invalid username or password\n");
        }
    }
    public static void main(String[] args) {
        Login l=new Login();
        Scanner s=new Scanner(System.in);
        String username,password;
        System.out.print("enter username: ");
        username=s.next();
        System.err.print("enter passworrd: ");
        password=s.next();
        l.isLogin(username,password);
        s.close();
    }
}