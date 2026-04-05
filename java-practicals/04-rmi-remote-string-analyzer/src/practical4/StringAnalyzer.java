package practical4;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface StringAnalyzer extends Remote {

    int countVowels(String input) throws RemoteException;

    int countWords(String input) throws RemoteException;

    String reverse(String input) throws RemoteException;
}
