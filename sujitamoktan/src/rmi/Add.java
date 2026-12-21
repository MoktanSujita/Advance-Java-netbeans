package rmi;

import java.rmi.*;

public interface Add extends Remote {
    int addition(int a, int b) throws RemoteException;
}