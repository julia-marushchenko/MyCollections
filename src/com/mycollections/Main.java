/**
 *  Java program to demonstrate HashSet<>.
 */

package com.mycollections;

import java.util.ArrayList;
import java.util.HashSet;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Declaring a HashSet.
        HashSet<ArrayList> set = new HashSet<>();

        // Creating ArrayList list.
        ArrayList<Integer> list = new ArrayList<>();

        // Creating ArrayList list1.
        ArrayList<Integer> list1 = new ArrayList<>();

        // Adding elements using method add().
        list.add(3);
        list.add(6);
        list.add(7);
        list.add(9);

        list1.add(2);
        list1.add(5);
        list1.add(9);
        list1.add(3);
        list1.add(11);

        set.add(list);
        set.add(list1);

        // Printing size of set.
        System.out.println(set.size());

    }
}