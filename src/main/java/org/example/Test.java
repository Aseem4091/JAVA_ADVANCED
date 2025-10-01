package org.example;

import java.util.LinkedList;

public class Test {
    public static void main(String[] args) {

        World world= new World(); //new state
        Thread t1= new Thread(world);
        t1.start(); // runnable state(wait that it can run)
        for (; ;) {
            System.out.println("HELLO");
        }
    }
}

