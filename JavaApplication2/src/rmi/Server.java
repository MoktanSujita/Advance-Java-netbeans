package rmi;

import java.rmi.*;
import java.rmi.registry.*;

public class Server {
    public static void main(String[] args) {
        try {
            System.setProperty("java.rmi.server.hostname", "127.0.0.1");

            CircleImpl obj = new CircleImpl();

            Registry reg = LocateRegistry.createRegistry(2000);
            reg.rebind("CircleService", obj);

            System.out.println("Server is ready");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}