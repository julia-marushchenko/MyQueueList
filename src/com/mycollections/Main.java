/**
 * Java program to use interface Queue. Object of LinkedList holds elements with links of previous and next elements.
 */

package com.mycollections;

import java.util.LinkedList;
import java.util.Queue;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating LinkedList with type Queue
        Queue<Double> myQueue = new LinkedList<>();

        // Printing size of myQueue.
        System.out.println("Size is " + myQueue.size());

        // Adding elements to a myQueue
        myQueue.offer(3.9);
        myQueue.offer(9.1);
        myQueue.offer(4.8);

        // Printing myQueue to console.
        System.out.println(myQueue);

        // Printing size of myQueue.
        System.out.println("Size is " + myQueue.size());

        // Printing head element
        System.out.println(myQueue.peek());

        // Printing myQueue to console.
        System.out.println(myQueue);

        // Printing size of myQueue.
        System.out.println("Size is " + myQueue.size());

        // Using method poll() to show and delete head element of myQueue
        System.out.println(myQueue.poll());

        // Printing myQueue to console.
        System.out.println(myQueue);

        // Printing size of myQueue.
        System.out.println("Size is " + myQueue.size());

    }
}