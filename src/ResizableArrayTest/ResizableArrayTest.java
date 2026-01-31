package ResizableArrayTest;

import java.sql.Array;
import java.util.Arrays;
import java.util.Scanner;
import java.util.LinkedList;

@SuppressWarnings("unchecked")

class ResizableArray <T>{
    private T[] array;
    public ResizableArray(){
        array = (T[]) new Object[1];
    }

    public void addElement(T element){
        int flag = 0;
        if (array[0] == null){
            array[0] = element;
        }
        else{
            for (int i = 1; i < array.length; i++) {
                if (array[array.length-1] != null){
                    flag = 1;
                    break;
                }
                if (array[i] == null){
                    array[i] = element;
                    break;
                }
            }
            if (flag == 1){
                T[] tmp_array = (T[]) new Object[array.length + 1];

                for (int i = 0; i < array.length; i++) {
                    tmp_array[i] = array[i];
                }

                tmp_array[array.length] = element;
                array = tmp_array;
            }
        }
    }

    public boolean removeElement(T element){
        for (int i = 0; i < array.length; i++) {
            if (array[i] == element){
                array[i] = null;
                return true;
            }
        }
        return false;
    }

    public boolean contains(T element){
        for (int i = 0; i < array.length; i++) {
            if (array[i] == element){
                return true;
            }
        }
        return false;
    }

    public Object[] toArray(){
        return array;
    }

    public boolean isEmpty(){
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null){
                return false;
            }
        }
        return true;
    }

    public int count(){
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null){
                sum++;
            }
        }
        return sum;
    }

    public T elementAt(int idx) throws Exception {
        int n = this.count();

        if (idx>=0 && idx<=n){
            if (array[idx] != null){
                return array[idx];
            }
            else{
                throw new ArrayIndexOutOfBoundsException();
            }
        }
        else{
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public T[] getArray() {
        return array;
    }

    public static <T> void copyAll(ResizableArray<? super T> dest, ResizableArray<? extends T> src){
        for (Object el : src.toArray()) {
            dest.addElement((T) el);
        }
    }

}

class IntegerArray extends ResizableArray<Integer>{

    public IntegerArray(){
        super();
    }

    Object[] arr = this.toArray();

    public double sum(){
        double s = 0;
        for (int i = 0; i < arr.length; i++) {
            s+= (Integer) arr[i];
        }
        return s;
    }

    public double mean(){
        if (this.count() == 0)
            return 0;

        return sum() / this.count();
    }

    public int countNonZero(){
        int c = 0;
        for (Object o : arr)
            if ((Integer) o != 0)
                c++;
        return c;
    }

    public IntegerArray distinct(){
        IntegerArray result = new IntegerArray();
        for (Object o : arr) {
            Integer val = (Integer) o;
            if (!result.contains(val))
                result.addElement(val);
        }
        return result;
    }

    public IntegerArray increment(int offset){
        IntegerArray result = new IntegerArray();
        for (Object o : arr)
            result.addElement((Integer) o + offset);
        return result;
    }

}

//class ArrayIndexOutOfBoundsException extends Exception{
//    public ArrayIndexOutOfBoundsException(){
//        System.out.println("aaaaaaaaaa");
//    }
//}

public class ResizableArrayTest {

    public static void main(String[] args) {
        Scanner jin = new Scanner(System.in);
        int test = jin.nextInt();
        if ( test == 0 ) { //test ResizableArray on ints
            ResizableArray<Integer> a = new ResizableArray<Integer>();
            System.out.println(a.count());
            int first = jin.nextInt();
            a.addElement(first);
            System.out.println(a.count());
            int last = first;
            while ( jin.hasNextInt() ) {
                last = jin.nextInt();
                a.addElement(last);
            }
            System.out.println(a.count());
            System.out.println(a.contains(first));
            System.out.println(a.contains(last));
            System.out.println(a.removeElement(first));
            System.out.println(a.contains(first));
            System.out.println(a.count());
        }
        if ( test == 1 ) { //test ResizableArray on strings
            ResizableArray<String> a = new ResizableArray<String>();
            System.out.println(a.count());
            String first = jin.next();
            a.addElement(first);
            System.out.println(a.count());
            String last = first;
            for ( int i = 0 ; i < 4 ; ++i ) {
                last = jin.next();
                a.addElement(last);
            }
            System.out.println(a.count());
            System.out.println(a.contains(first));
            System.out.println(a.contains(last));
            System.out.println(a.removeElement(first));
            System.out.println(a.contains(first));
            System.out.println(a.count());
            ResizableArray<String> b = new ResizableArray<String>();
            ResizableArray.copyAll(b, a);
            System.out.println(b.count());
            System.out.println(a.count());
            System.out.println(a.contains(first));
            System.out.println(a.contains(last));
            System.out.println(b.contains(first));
            System.out.println(b.contains(last));
            ResizableArray.copyAll(b, a);
            System.out.println(b.count());
            System.out.println(a.count());
            System.out.println(a.contains(first));
            System.out.println(a.contains(last));
            System.out.println(b.contains(first));
            System.out.println(b.contains(last));
            System.out.println(b.removeElement(first));
            System.out.println(b.contains(first));
            System.out.println(b.removeElement(first));
            System.out.println(b.contains(first));

            System.out.println(a.removeElement(first));
            ResizableArray.copyAll(b, a);
            System.out.println(b.count());
            System.out.println(a.count());
            System.out.println(a.contains(first));
            System.out.println(a.contains(last));
            System.out.println(b.contains(first));
            System.out.println(b.contains(last));
        }
        if ( test == 2 ) { //test IntegerArray
            IntegerArray a = new IntegerArray();
            System.out.println(a.isEmpty());
            while ( jin.hasNextInt() ) {
                a.addElement(jin.nextInt());
            }
            jin.next();
            System.out.println(a.sum());
            System.out.println(a.mean());
            System.out.println(a.countNonZero());
            System.out.println(a.count());
            IntegerArray b = a.distinct();
            System.out.println(b.sum());
            IntegerArray c = a.increment(5);
            System.out.println(c.sum());
            if ( a.sum() > 100 )
                ResizableArray.copyAll(a, a);
            else
                ResizableArray.copyAll(a, b);
            System.out.println(a.sum());
            System.out.println(a.removeElement(jin.nextInt()));
            System.out.println(a.sum());
            System.out.println(a.removeElement(jin.nextInt()));
            System.out.println(a.sum());
            System.out.println(a.removeElement(jin.nextInt()));
            System.out.println(a.sum());
            System.out.println(a.contains(jin.nextInt()));
            System.out.println(a.contains(jin.nextInt()));
        }
        if ( test == 3 ) { //test insanely large arrays
            LinkedList<ResizableArray<Integer>> resizable_arrays = new LinkedList<ResizableArray<Integer>>();
            for ( int w = 0 ; w < 500 ; ++w ) {
                ResizableArray<Integer> a = new ResizableArray<Integer>();
                int k =  2000;
                int t =  1000;
                for ( int i = 0 ; i < k ; ++i ) {
                    a.addElement(i);
                }

                a.removeElement(0);
                for ( int i = 0 ; i < t ; ++i ) {
                    a.removeElement(k-i-1);
                }
                resizable_arrays.add(a);
            }
            System.out.println("You implementation finished in less then 3 seconds, well done!");
        }
    }

}
