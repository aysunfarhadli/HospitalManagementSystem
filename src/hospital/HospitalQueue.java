package hospital;

import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

public class HospitalQueue<T extends Patient> {
    private Deque<T> queue;

    public HospitalQueue() {
        queue = new LinkedList<>();
    }



    public void add(T item) {
        queue.addLast(item);
    }

    public void addFirst(T item) {
        queue.addFirst(item);
    }

    public T remove() {
        return queue.pollFirst();
    }

public T peek() {
        return queue.peekFirst();
    }


    public void listAll() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        for (T patient : queue) {
            System.out.println(patient);
        }
    }


    public boolean isEmpty(){
        return queue.isEmpty();
    }

    public boolean removeById(int id) {
        Iterator<T> iterator = queue.iterator();
        while (iterator.hasNext()) {
            T p = iterator.next();
            if (p.getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public boolean updateIllness(int id, String illness) {
        for (T p : queue) {
            if (p.getId() == id) {
                p.setIllness(illness);
                return true;
            }
        }
        return false;
    }



    public boolean containsId(int id) {
        for (T p : queue) {
            if (p.getId() == id) return true;
        }
        return false;
    }
}
