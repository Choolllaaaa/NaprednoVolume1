package MinAndMax;


import java.util.*;


class MinMax<T extends Comparable<T>> {
    private T currentMin;
    private T currentMax;
    private int countMin;
    private int countMax;
    private int others;

    public MinMax() {
        currentMin = null;
        currentMax = null;
        countMin = 0;
        countMax = 0;
        others = 0;
    }

    public void update(T element) {

        if (currentMin == null) {
            currentMin = element;
            currentMax = element;
            countMin = 1;
            countMax = 0;
            return;
        }

        if (currentMin.compareTo(currentMax) == 0) {
            int cmp = element.compareTo(currentMin);
            if (cmp == 0) {
                countMin++;
            } else if (cmp < 0) {
                currentMax = currentMin;
                countMax = countMin;
                currentMin = element;
                countMin = 1;
            } else {
                currentMax = element;
                countMax = 1;
            }
            return;
        }

        int cmpMin = element.compareTo(currentMin);
        int cmpMax = element.compareTo(currentMax);

        if (cmpMin < 0) {
            others += countMin;
            currentMin = element;
            countMin = 1;
        } else if (cmpMax > 0) {
            others += countMax;
            currentMax = element;
            countMax = 1;
        } else if (cmpMin == 0) {
            countMin++;
        } else if (cmpMax == 0) {
            countMax++;
        } else {
            others++;
        }
    }

    public T min() {
        return currentMin;
    }

    public T max() {
        return currentMax;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d \n", currentMin, currentMax, others);
    }
}

public class MinAndMax {
    public static void main(String[] args) throws ClassNotFoundException {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        MinMax<String> strings = new MinMax<String>();
        for(int i = 0; i < n; ++i) {
            String s = scanner.next();
            strings.update(s);
        }
        System.out.println(strings);
        MinMax<Integer> ints = new MinMax<Integer>();
        for(int i = 0; i < n; ++i) {
            int x = scanner.nextInt();
            ints.update(x);
        }
        System.out.println(ints);
    }
}







//moj kod:


//import java.util.*;
//
//class MinMax<T extends Comparable<T>> {
//    int n;
//    T current_max;
//    T current_min;
//
//    public MinMax(){
//        this.n = 0;
//        this.current_min = null;
//        this.current_max = null;
//    }
//
//    public void update(T element) {
//        if (current_min == null && current_max == null) {
//            current_min = element;
//            current_max = element;
//            n = 1;
//            return;
//        }
//
//        if (element.compareTo(current_min) < 0) {
//            current_min = element;
//            n++;
//        }
//
//        else if (element.compareTo(current_max) > 0) {
//            current_max = element;
//            n++;
//        }
//    }
//
//    public T max(){
//        return current_max;
//    }
//
//    public T min(){
//        return current_min;
//    }
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append(this.min() + " " + this.max() + " " + this.n + "\n");
//        return sb.toString();
//    }
//}
//
//public class MinAndMax {
//    public static void main(String[] args) throws ClassNotFoundException {
//        Scanner scanner = new Scanner(System.in);
//        int n = scanner.nextInt();
//        MinMax<String> strings = new MinMax<String>();
//        for(int i = 0; i < n; ++i) {
//            String s = scanner.next();
//            strings.update(s);
//        }
//        System.out.println(strings);
//        MinMax<Integer> ints = new MinMax<Integer>();
//        for(int i = 0; i < n; ++i) {
//            int x = scanner.nextInt();
//            ints.update(x);
//        }
//        System.out.println(ints);
//    }
//}