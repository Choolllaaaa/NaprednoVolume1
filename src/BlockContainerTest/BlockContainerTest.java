//package BlockContainerTest;
//
//import java.util.*;
//
//@SuppressWarnings("unchecked")
//
//class Block<T extends Comparable<T>>{
//    private List<T> elements;
//    public Block(){
//        elements = new ArrayList<>();
//    }
//
//    public List<T> getElements() {
//        return elements;
//    }
//
//    public void addElementToBlock(T element) {
//        elements.add(element);
//    }
//
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("[");
//        for (T e : elements){
//            sb.append(e + ", ");
//        }
//        sb.append("]");
//        return sb.toString();
//    }
//
//}
//
//class BlockContainer<T extends Comparable<T>>{
//    int n;
//    List<Block<T>> blocks;
//
//    public BlockContainer(int n){
//        this.n = n;
//        blocks = new ArrayList<>(0);
//    }
//
//    public void add(T a) {
//        if (blocks.isEmpty()) {
//            Block<T> block = new Block<>();
//            block.addElementToBlock(a);
//            blocks.add(block);
//            return;
//        }
//
//        Block<T> last = blocks.get(blocks.size() - 1);
//
//        if (last.getElements().size() >= n) {
//            Block<T> newBlock = new Block<>();
//            newBlock.addElementToBlock(a);
//            blocks.add(newBlock);
//        } else {
//            last.addElementToBlock(a);
//        }
//    }
//
//    public boolean remove(T a){
//        if (blocks.isEmpty()){
//            return false;
//        }
//        if (blocks.get(blocks.size()-1).getElements().size() == 1){
//            blocks.get(blocks.size()-1).getElements().remove(a);
//            blocks.remove(blocks.get(blocks.size()-1));
//            return false;
//        }
//        else{
//            blocks.get(blocks.size()-1).getElements().remove(a);
//            return true;
//        }
//    }
//
//    public void sort() {
//        // First: sort elements inside each block
//        for (Block<T> b : blocks) {
//            Collections.sort(b.getElements());
//        }
//
//        // Then: sort the blocks by their first element
//        blocks.sort(Comparator.comparing(
//                b -> b.getElements().get(0)        // key extractor
//        ));
//    }
//
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        for (Block<T> b : blocks){
//            sb.append(b.toString() + ",");
//        }
//        return sb.toString();
//    }
//}
//
//public class BlockContainerTest {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        int n = scanner.nextInt();
//        int size = scanner.nextInt();
//        BlockContainer<Integer> integerBC = new BlockContainer<Integer>(size);
//        scanner.nextLine();
//        Integer lastInteger = null;
//        for(int i = 0; i < n; ++i) {
//            int element = scanner.nextInt();
//            lastInteger = element;
//            integerBC.add(element);
//        }
//        System.out.println("+++++ Integer Block Container +++++");
//        System.out.println(integerBC);
//        System.out.println("+++++ Removing element +++++");
//        integerBC.remove(lastInteger);
//        System.out.println("+++++ Sorting container +++++");
//        integerBC.sort();
//        System.out.println(integerBC);
//        BlockContainer<String> stringBC = new BlockContainer<String>(size);
//        String lastString = null;
//        for(int i = 0; i < n; ++i) {
//            String element = scanner.next();
//            lastString = element;
//            stringBC.add(element);
//        }
//        System.out.println("+++++ String Block Container +++++");
//        System.out.println(stringBC);
//        System.out.println("+++++ Removing element +++++");
//        stringBC.remove(lastString);
//        System.out.println("+++++ Sorting container +++++");
//        stringBC.sort();
//        System.out.println(stringBC);
//    }
//}
//
//
//
//
