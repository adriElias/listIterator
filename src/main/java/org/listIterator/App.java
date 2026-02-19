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

        List<Integer> reversedList = new ArrayList<>();

        for (int i = integers.size() - 1; i >= 0; i--) {
            reversedList.add(integers.get(i));
        }

        System.out.println("Copy list reversed: " + reversedList);

        System.out.println("--- List Iterator ---");

        List<Integer> reversedIterator = new ArrayList<>();
        ListIterator<Integer> iterator = integers.listIterator(integers.size());

        while (iterator.hasPrevious()) {
            int element = iterator.previous();
            reversedIterator.add(element);
        }

        System.out.println("Reversed List with ListIterator: " + reversedIterator);

    }
}
