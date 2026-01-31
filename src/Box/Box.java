package Box;
import java.util.*;

public class Box<T>{
    Random r = new Random();
    private ArrayList<T> list;
    public Box(){
        list = new ArrayList<>();
    }
    public void add(T item){
        list.add(item);
    }
    public boolean isEmpty(){
        return list == null;
    }
    public T drawItem(){
        if (list.isEmpty()){
            return null;
        }
        else{
            return list.get(r.nextInt(list.size()));
        }
    }
    public static void main(String[] args) {
        Box<Integer> box1 = new Box<Integer>();
        box1.add(12);
        box1.add(123245);
        box1.add(11232);
        box1.add(126);

        Box<String> box2 = new Box<String>();
        box2.add("akjufae");
        box2.add("akjufaSDFSe");
        box2.add("gggggfae");
        box2.add("dsdsdsdsde");

        System.out.println(box2.drawItem());
        System.out.println(box1.drawItem());
    }
}
