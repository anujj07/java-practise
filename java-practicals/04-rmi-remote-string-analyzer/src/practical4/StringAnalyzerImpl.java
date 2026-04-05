package practical4;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class StringAnalyzerImpl extends UnicastRemoteObject implements StringAnalyzer {

    public StringAnalyzerImpl() throws RemoteException {
        super();
    }

    @Override
    public int countVowels(String input) throws RemoteException {
        int count = 0;
        String lower = input.toLowerCase();
        for (int index = 0; index < lower.length(); index++) {
            char current = lower.charAt(index);
            if (current == 'a' || current == 'e' || current == 'i' || current == 'o' || current == 'u') {
                count++;
            }
        }
        return count;
    }

    @Override
    public int countWords(String input) throws RemoteException {
        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        return trimmed.split("\\s+").length;
    }

    @Override
    public String reverse(String input) throws RemoteException {
        return new StringBuilder(input).reverse().toString();
    }
}
