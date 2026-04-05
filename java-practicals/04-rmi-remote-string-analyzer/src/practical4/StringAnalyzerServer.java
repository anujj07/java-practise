package practical4;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class StringAnalyzerServer {

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            StringAnalyzer analyzer = new StringAnalyzerImpl();
            Naming.rebind("StringAnalyzerService", analyzer);
            System.out.println("RMI String Analyzer server started.");
        } catch (Exception exception) {
            System.out.println("Server error: " + exception.getMessage());
        }
    }
}
