class AppConfig {
    private static final String APP_NAME,VERSION; private static final int MAX_SESSIONS;
    static { APP_NAME="Campus Portal"; VERSION="2.1"; MAX_SESSIONS=500;
        System.out.println("Application configuration initialized."); }
    static void display(){System.out.println("Application: "+APP_NAME+
        "\nVersion: "+VERSION+"\nMaximum sessions: "+MAX_SESSIONS);}
    static boolean supportsVersion(String v){return VERSION.equals(v);}
}
public class Q4_ApplicationConfigurationManagement {
    public static void main(String[] args){
        AppConfig.display();
        System.out.println("Supports 2.1? "+AppConfig.supportsVersion("2.1"));
        System.out.println("Supports 3.0? "+AppConfig.supportsVersion("3.0"));
    }
}
