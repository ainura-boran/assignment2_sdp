package app;

import factory.*;
import product.*;

public class Main {
    public static void main(String[] args) {
        StudentFactory seFactory = new SeFactory();
        Client seClient = new Client(seFactory);
        seClient.show();

        System.out.println("------");

        StudentFactory mtFactory = new MtFactory();
        Client mtClient = new Client(mtFactory);
        mtClient.show();
    }
}
