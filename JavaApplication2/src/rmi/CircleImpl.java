package rmi;

import java.rmi.*;
import java.rmi.server.*;

public class CircleImpl extends UnicastRemoteObject
        implements Circle {

    public CircleImpl() throws RemoteException {
        super();
    }

    public double acceptRadius(double r)
            throws RemoteException {

        System.out.println("Radius received: " + r);
        return r;
    }
}