package datastructures;

import java.util.LinkedList;
import java.util.Queue;
import model.Passenger;

public class WaitingQueue {
    private Queue<Passenger> queue = new LinkedList<>();

    public void addPassenger(Passenger p) {
        queue.add(p);
        System.out.println(p.getName() + " added to waiting list.");
    }

    public Passenger processNext() {
        return queue.poll();
    }

    public boolean isEmpty() { return queue.isEmpty(); }
    
    // ✅ size() method එක
    public int size() { return queue.size(); }
}