package PriorityQueue;
import java.util.*;

public class PriorityQueue <T>{
    ArrayList<T> queue;
    ArrayList<Integer> priorities;

    public PriorityQueue(){
        queue = new ArrayList<>();
        priorities = new ArrayList<>();
    }

    public void add(T item, Integer priority){
        queue.add(item);
        priorities.add(priority);
    }

    public T remove(){
        if (queue.isEmpty()){
            return null;
        }

        int max = 0;
        int index = 0;

        for (int i = 0; i < priorities.size(); i++) {
            if (priorities.get(i) > max){
                max = priorities.get(i);
                index = i;
            }
        }

        T item = queue.get(index);

        queue.remove(index);
        priorities.remove(index);

        return item;
    }

    public static void main(String[] args) {
        PriorityQueue<String> q = new PriorityQueue<String>();
        q.add("X", 10);
        q.add("Y", 1);
        q.add("Z", 3);
        System.out.println(q.remove()); // Returns X
        System.out.println(q.remove()); // Returns Z
        System.out.println(q.remove()); // Returns Y
    }
}
