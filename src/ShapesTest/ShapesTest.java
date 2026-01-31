package ShapesTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

enum Color {
    RED, GREEN, BLUE
}

interface Scalable{
    void scale(float scaleFactor);
}

interface Stackable{
    float weight();
}

class Shape implements Scalable,Stackable{
    public String id;
    public Color color;

    public Shape(String id, Color color){
        this.id = id;
        this.color = color;
    }

    @Override
    public void scale(float scaleFactor) {}

    @Override
    public float weight() {return 0;}
    @Override
    public String toString() {
        return null;
    }
}

class Circle extends Shape{
    public float radius;

    public Circle(String id, Color color, float radius){
        super(id, color);
        this.radius = radius;
    }
    @Override
    public void scale(float scaleFactor) {
        this.radius = this.radius*scaleFactor;
    }

    @Override
    public float weight() {
        return (float) (radius*radius*Math.PI);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("C: ").append(this.id + "   ");
        if (this.color == Color.RED) {
            sb.append(this.color + "          ");
        } else if (this.color == Color.BLUE) {
            sb.append(this.color + "         ");
        } else if (this.color == Color.GREEN) {
            sb.append(this.color + "        ");
        }
        if(weight()<10.00){
            sb.append("   ");
        }
        else if(weight()<100.00){
            sb.append("  ");
        }
        else if(weight()<1000.00){
            sb.append(" ");
        }
        sb.append(String.format("%.2f", weight())).append("\n");
        return sb.toString();
    }
}

class Rectangle extends Shape{
    public float width;
    public float height;

    public Rectangle(String id, Color color, float width, float height){
        super(id, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public void scale(float scaleFactor) {
        this.width = this.width*scaleFactor;
        this.height = this.height*scaleFactor;
    }

    @Override
    public float weight() {
        return width*height;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("R: ").append(this.id + "   ");
        if (this.color == Color.RED) {
            sb.append(this.color + "           ");
        } else if (this.color == Color.BLUE) {
            sb.append(this.color + "          ");
        } else if (this.color == Color.GREEN) {
            sb.append(this.color + "         ");
        }
        if(weight()<10.00){
            sb.append("  ");
        }
        else if(weight()<100.00){
            sb.append(" ");
        }
        sb.append(String.format("%.2f", weight())).append("\n");
        return sb.toString();
    }
}


class Canvas {

    List<Shape> shapes;

    public Canvas(){
        shapes = new ArrayList<>();
    }

    void add(String id, Color color, float radius) {
        Circle c = new Circle(id, color, radius);
        if (shapes.isEmpty()) {
            shapes.add(c);
            return;
        }
        boolean inserted = false;
        for (int i = 0; i < shapes.size(); i++) {
            if (c.weight() > shapes.get(i).weight()) {
                shapes.add(i, c);
                inserted = true;
                break;
            }
        }
        if (!inserted) shapes.add(c);
    }

    void add(String id, Color color, float width, float height) {
        Rectangle r = new Rectangle(id, color, width, height);
        if (shapes.isEmpty()) {
            shapes.add(r);
            return;
        }
        boolean inserted = false;
        for (int i = 0; i < shapes.size(); i++) {
            if (r.weight() > shapes.get(i).weight()) {
                shapes.add(i, r);
                inserted = true;
                break;
            }
        }
        if (!inserted) shapes.add(r);
    }

    void scale(String id, float scaleFactor) {
        Shape shape = null;
        for (int i = 0; i < shapes.size(); i++) {
            if (Objects.equals(shapes.get(i).id, id)) {
                shape = shapes.remove(i);
                break;
            }
        }

        if (shape != null) {
            shape.scale(scaleFactor);
            boolean inserted = false;
            for (int i = 0; i < shapes.size(); i++) {
                if (shape.weight() > shapes.get(i).weight()) {
                    shapes.add(i, shape);
                    inserted = true;
                    break;
                }
            }
            if (!inserted) shapes.add(shape);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < shapes.size(); i++) {
           sb.append(shapes.get(i).toString());
        }
        return sb.toString();
    }
}


public class ShapesTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Canvas canvas = new Canvas();
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            int type = Integer.parseInt(parts[0]);
            String id = parts[1];
            if (type == 1) {
                Color color = Color.valueOf(parts[2]);
                float radius = Float.parseFloat(parts[3]);
                canvas.add(id, color, radius);
            } else if (type == 2) {
                Color color = Color.valueOf(parts[2]);
                float width = Float.parseFloat(parts[3]);
                float height = Float.parseFloat(parts[4]);
                canvas.add(id, color, width, height);
            } else if (type == 3) {
                float scaleFactor = Float.parseFloat(parts[2]);
                System.out.println("ORIGNAL:");
                System.out.print(canvas);
                canvas.scale(id, scaleFactor);
                System.out.printf("AFTER SCALING: %s %.2f\n", id, scaleFactor);
                System.out.print(canvas);
            }

        }
    }
}

