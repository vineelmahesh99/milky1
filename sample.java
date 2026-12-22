cat << 'EOF' > HelloJenkins.java
public class HelloJenkins {
    public static void main(String[] args) {
        System.out.println("=== Jenkins Freestyle Build Started ===");

        String jobName = System.getenv("JOB_NAME");
        if (jobName != null) {
            System.out.println("Running Jenkins Job: " + jobName);
        } else {
            System.out.println("Running locally.");
        }

        printMessage("Java compilation and execution succeeded.");
        System.out.println("=== Build Completed Successfully ===");
    }

    public static void printMessage(String message) {
        System.out.println("Status: " + message);
    }
}
EOF

java -version
javac HelloJenkins.java
java HelloJenkins
