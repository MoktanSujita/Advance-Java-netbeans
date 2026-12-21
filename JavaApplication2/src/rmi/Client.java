package rmi;

import java.rmi.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            Circle obj = (Circle) Naming.lookup(
            "rmi://127.0.0.1:2000/CircleService");

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter radius: ");
            double r = sc.nextDouble();

            double radius = obj.acceptRadius(r);

            double area = Math.PI * radius * radius;

            System.out.println("Area = " + area);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}