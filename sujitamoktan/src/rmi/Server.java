package rmi;

import rmi.AddImpl;
import java.rmi.*;
import java.rmi.registry.*;

public class Server {
    public static void main(String[] args) {
        try {
            AddImpl obj = new AddImpl();

            LocateRegistry.createRegistry(1099);
            Naming.rebind("AddService", obj);

            System.out.println("Server is running");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}