class Configuration {
    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "MyApplication";
        version = "1.0";
        maxUsers = 100;
        System.out.println("Application Loaded");
    }

    static void display() {
        System.out.println("Application: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}

public class Q4_ApplicationConfiguration {
    public static void main(String[] args) {
        Configuration.display();
        Configuration.checkVersion("1.0");
    }
}
