package rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Add extends Remote {
    int addition(int a, int b) throws RemoteException;
}