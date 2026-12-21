package rmi;

import java.rmi.*;

public interface Circle extends Remote {
    double acceptRadius(double r) throws RemoteException;
}