package org.listIterator;

import java.util.*;

public class App {
    public static void main(String[] args) {
        System.out.println("--- List Iterator ---");

        System.out.println("--- Multiples of 3 ---");
        List<Integer> integers = new ArrayList<>();

        integers.add(3);
        integers.add(6);
        integers.add(9);
        integers.add(12);
        integers.add(15);

        System.out.println("Original list: " + integers);

    }
}
