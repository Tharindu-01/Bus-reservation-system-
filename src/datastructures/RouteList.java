package datastructures;

import model.Bus;

public class RouteList {
    class Node {
        Bus data;
        Node next;
        Node(Bus data) { this.data = data; }
    }

    private Node head;

    public void addBus(Bus bus) {
        Node newNode = new Node(bus);
        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    public void displayBuses() {
        Node temp = head;
        while (temp != null) {
            System.out.println("Route: " + temp.data.getBusName());
            temp = temp.next;
        }
    }

    public boolean removeBus(String name) {
        if (head == null) return false;
        if (head.data.getBusName().equals(name)) { head = head.next; return true; }
        Node prev = head;
        Node curr = head.next;
        while (curr != null) {
            if (curr.data.getBusName().equals(name)) {
                prev.next = curr.next;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    
    public int size() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }
}