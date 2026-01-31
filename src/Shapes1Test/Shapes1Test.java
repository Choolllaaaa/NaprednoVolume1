package Shapes1Test;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Shape{
    int size;
    public Shape(int size){
        this.size = size;
    }
}

class Canvas{
    String id;
    List<Shape> shapes;

    public Canvas(String id){
        this.id = id;
        shapes = new ArrayList<>();
    }

    public int getPerimeter(){
        int p = 0;
        for (int i = 0; i < shapes.size(); i++) {
            p+=shapes.get(i).size*4;
        }
        return p;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.id + " " + shapes.size() + " " + this.getPerimeter());
        return sb.toString();
    }
}

class comparePerimeter implements Comparator<Canvas> {
    @Override
    public int compare(Canvas canvas1, Canvas canvas2) {
        return Integer.compare(canvas2.getPerimeter(), canvas1.getPerimeter());
    }
}

class ShapesApplication{
    List<Canvas> canvases;
    int num = 0;
    public ShapesApplication(){
        canvases = new ArrayList<>();
    }

    public int readCanvases (InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String line = reader.readLine();
        while (line!=null && !line.isEmpty()){
            String[]splitted = line.split("\\s+");
            String id = splitted[0];
            Canvas c = new Canvas(id);
            for (int i = 1; i < splitted.length; i++) {
                Shape shape = new Shape(Integer.parseInt(splitted[i]));
                c.shapes.add(shape);
                num++;
            }
            canvases.add(c);
            line = reader.readLine();
        }
        return num;
    }

    public void printLargestCanvasTo (OutputStream outputStream){
        PrintWriter pw = new PrintWriter(new OutputStreamWriter(outputStream));
        canvases.sort(new comparePerimeter());
        pw.write(canvases.get(0).toString());
        pw.flush();
    }
}

public class Shapes1Test {

    public static void main(String[] args) {
        ShapesApplication shapesApplication = new ShapesApplication();

        System.out.println("===READING SQUARES FROM INPUT STREAM===");
        try {
            System.out.println(shapesApplication.readCanvases(System.in));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("===PRINTING LARGEST CANVAS TO OUTPUT STREAM===");
        shapesApplication.printLargestCanvasTo(System.out);

    }
}





































//package Shapes1Test;
//import java.io.*;
//import java.util.*;
//import java.util.stream.Collectors;
//
//class Shape{
//    public int n;
//    public int perimeter_sum;
//    public String shape_id;
//
//    public Shape(int n, int perimeter_sum, String shape_id){
//        this.n = n;
//        this.perimeter_sum = perimeter_sum;
//        this.shape_id = shape_id;
//    }
//
//    public static Shape createShape(String line){
//        String[] sentence = line.split("\\s+");
//        String shape_id = sentence[0];
//        int n = sentence.length - 1;
//        int perimeter_sum = 0;
//        for (int i = 1; i < sentence.length; i++) {
//            perimeter_sum += (Integer.parseInt(sentence[i]) * 4);
//        }
//
//        return new Shape(n, perimeter_sum, shape_id);
//    }
//}
//
//class ShapesApplication{
//    public ShapesApplication(){}
//
//    List<Shape> lista = new ArrayList<>();
//
//    public int readCanvases (InputStream in){
//        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
//
//        lista = reader.lines()
//                .filter((Objects::nonNull))
//                .map(Shape::createShape)
//                .collect(Collectors.toList());
//
//        int sum_shapes = 0;
//
//        for (int i = 0; i < lista.size(); i++) {
//            sum_shapes += lista.get(i).n;
//        }
//
//        return sum_shapes;
//    }
//
//    public void printLargestCanvasTo(OutputStream outputStream){
//        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(outputStream));
//        Shape shape = null;
//        int max_p = 0;
//        for (int i = 0; i < lista.size(); i++) {
//            if (lista.get(i).perimeter_sum >= max_p){
//                max_p = lista.get(i).perimeter_sum;
//                shape = lista.get(i);
//            }
//        }
//
//        try {
//            writer.write(shape.shape_id + " " + shape.n + " " + shape.perimeter_sum);
//            writer.flush();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//
//    }
//}
//
//public class Shapes1Test {
//
//    public static void main(String[] args){
//        ShapesApplication shapesApplication = new ShapesApplication();
//
//        System.out.println("===READING SQUARES FROM INPUT STREAM===");
//        System.out.println(shapesApplication.readCanvases(System.in));
//        System.out.println("===PRINTING LARGEST CANVAS TO OUTPUT STREAM===");
//        shapesApplication.printLargestCanvasTo(System.out);
//
//    }
//}