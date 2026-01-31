package Shapes2Test;

import java.io.*;
import java.util.ArrayList;
import java.util.*;
import java.util.Objects;
import java.util.stream.Collectors;

class IrregularCanvasException extends Exception {
    public IrregularCanvasException(String canvas_id, double max_area){
        super(String.format("Canvas %s has a shape with area larger than %.2f", canvas_id,max_area));
    }
}

class Shape implements Comparable<Shape>{

    public String id;
    public int total_shapes;
    public int total_circles;
    public int total_squares;
    public double min_area;
    public double max_area;
    public double average_area;
    public double total_area;

    List<Double> areas = new ArrayList<>();

    public Shape(String id, int total_shapes, int total_circles, int total_squares, double min_area, double max_area, double average_area, double total_area,  List<Double> areas){
        this.id = id;
        this.total_shapes = total_shapes;
        this.total_circles = total_circles;
        this.total_squares = total_squares;
        this.min_area = min_area;
        this.max_area = max_area;
        this.average_area = average_area;
        this.total_area = total_area;
        this.areas = areas;
    }

    public static Shape checkValid(String line, double maxArea){
        String []sentences = line.split("\\s+");
        String id = sentences[0];
//        for (int i = 1; i < sentences.length; i++) {
//            if (i%2!=0){
//                double area = calculateArea(sentences[i], Integer.parseInt(sentences[i+1]));
//                if (area > maxArea){
//                    throw new IrregularCanvasException(id, maxArea);
//                }
//            }
//        }

        int total_shapes = (sentences.length-1)/2;
        int total_circles = 0;
        int total_squares = 0;
        double min_area = 0;
        double max_area = 0;
        double total_area = 0;
        double average_area = 0;
        List<Double> areas = new ArrayList<>();

        for (int i = 1; i < sentences.length; i++) {
            if (i%2!=0){
                if (sentences[i].equalsIgnoreCase("c")){
                    total_circles++;
                    average_area += calculateArea("c", Integer.parseInt(sentences[i+1]));
                    total_area += calculateArea("c", Integer.parseInt(sentences[i+1]));
                    areas.add(calculateArea("c", Integer.parseInt(sentences[i+1])));
                }
                if (sentences[i].equalsIgnoreCase("s")){
                    total_squares++;
                    average_area += calculateArea("s", Integer.parseInt(sentences[i+1]));
                    total_area += calculateArea("s", Integer.parseInt(sentences[i+1]));
                    areas.add(calculateArea("s", Integer.parseInt(sentences[i+1])));
                }
            }
        }

        Collections.sort(areas);
        average_area = average_area / total_shapes;
        min_area = areas.get(0);
        max_area = areas.get(areas.size()-1);

        return new Shape(id, total_shapes, total_circles, total_squares, min_area, max_area, average_area, total_area, areas);

    }

    public static double calculateArea(String t, int num){
        t = t.toLowerCase();
        if (t.equals("c")){
            return num*num*Math.PI;
        }
        else{
            return num*num;
        }
    }

    @Override
    public int compareTo(Shape o) {
        return Double.compare(o.total_area, this.total_area);
    }

    @Override
    public String toString() {
        return String.format("%s %d %d %d %.2f %.2f %.2f",id,total_shapes, total_circles, total_squares, min_area, max_area, average_area);
    }
}

class ShapesApplication{
    double maxArea;
    public ShapesApplication(double maxArea){
        this.maxArea = maxArea;
    }

    List<Shape> lista = new ArrayList<>();

    public void readCanvases (InputStream inputStream){
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

        reader.lines()
                .filter(Objects::nonNull)
                .forEach(line -> {
                    try {
                        Shape s = Shape.checkValid(line, maxArea);
                        for(int i=0;i< s.areas.size();i++){
                            if (s.areas.get(i) > maxArea){
                                throw new IrregularCanvasException(s.id, maxArea);
                            }
                        }
                        lista.add(s);
                    } catch (IrregularCanvasException e) {
                        System.out.println(e.getMessage());
                    }

                });
    }

    public void printCanvases(OutputStream os){
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(os));

        Collections.sort(lista);

        for (int i = 0; i < lista.size(); i++) {
            writer.println(lista.get(i));
        }

        writer.flush();

    }
}

public class Shapes2Test {

    public static void main(String[] args) {

        ShapesApplication shapesApplication = new ShapesApplication(10000);

        System.out.println("===READING CANVASES AND SHAPES FROM INPUT STREAM===");
        shapesApplication.readCanvases(System.in);

        System.out.println("===PRINTING SORTED CANVASES TO OUTPUT STREAM===");
        shapesApplication.printCanvases(System.out);

    }
}