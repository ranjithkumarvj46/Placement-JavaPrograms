class LoginUser {
    private String username,password; private int attempts=0; private boolean locked=false;
    private static final int MAX_ATTEMPTS;
    static {MAX_ATTEMPTS=3;System.out.println("Security policy loaded. Maximum attempts: "+MAX_ATTEMPTS);}
    LoginUser(String u,String p){username=u;password=p;}
    static boolean canLogin(LoginUser u){return u!=null&&!u.locked&&u.attempts<MAX_ATTEMPTS;}
    boolean login(String entered){
        if(!canLogin(this)){System.out.println(username+": Account locked; login denied.");return false;}
        if(password.equals(entered)){attempts=0;System.out.println(username+": Login successful.");return true;}
        attempts++;System.out.println(username+": Incorrect password ("+attempts+"/"+MAX_ATTEMPTS+").");
        if(attempts>=MAX_ATTEMPTS){locked=true;System.out.println(username+": Account locked.");}
        return false;
    }
}
public class Q9_LoginSecurityManagement {
    public static void main(String[] args){
        LoginUser a=new LoginUser("arun","pass123"),b=new LoginUser("priya","hello"),c=new LoginUser("kumar","java");
        a.login("pass123");System.out.println();
        b.login("wrong");b.login("hello");System.out.println();
        c.login("bad1");c.login("bad2");c.login("bad3");c.login("java");
    }
}
