package org.example.ebac.filas;

import java.util.PriorityQueue;
import java.util.Queue;

public class ExemplosPriorityQueue {
    public static void main(String[] args) {
        exemploPriorityQueueSimples();
    }

    static void exemploPriorityQueueSimples() {
        Queue<String> queue = new PriorityQueue<String>();
        queue.add("Banana");
        queue.add("Maçã");
        queue.add("Laranja");

        while (!queue.isEmpty()) {
            System.out.println(queue.remove());
        }
    }
}
