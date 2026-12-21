package rmi;
import java.rmi.RemoteException;
import java.rmi.server.*;

public class AddImpl extends UnicastRemoteObject implements Add {

    public AddImpl() throws RemoteException {
        super();
    }

    public int addition(int a, int b) throws RemoteException {
        return a + b;
    }
}