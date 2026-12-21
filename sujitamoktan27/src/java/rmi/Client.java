package rmi;

import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            Add obj = (Add) Naming.lookup(
                "rmi://localhost:1099/AddService");

            int result = obj.addition(10, 20);

            System.out.println("Sum = " + result);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}