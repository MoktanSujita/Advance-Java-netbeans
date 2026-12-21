package rmi;

import java.rmi.*;

public class Client {
    public static void main(String[] args) {
        try {
            Add obj = (Add) Naming.lookup(
                "rmi://localhost:1099/AddService");

            int result = obj.addition(50, 100);

            System.out.println("Sum = " + result);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}