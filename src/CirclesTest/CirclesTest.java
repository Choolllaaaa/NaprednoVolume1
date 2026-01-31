package CirclesTest;

import java.util.*;

enum TYPE {
    POINT,
    CIRCLE
}

enum DIRECTION {
    UP,
    DOWN,
    LEFT,
    RIGHT
}

interface Movable {
    public void moveUp() throws ObjectCanNotBeMovedException;

    public void moveDown() throws ObjectCanNotBeMovedException;

    public void moveLeft() throws ObjectCanNotBeMovedException;

    public void moveRight() throws ObjectCanNotBeMovedException;

    public int getCurrentXPosition();

    public int getCurrentYPosition();

    public int getXspeed();

    public int getYspeed();
}

class MovablePoint implements Movable {
    int x;
    int y;
    int xSpeed;
    int ySpeed;

    public MovablePoint(int x, int y, int xSpeed, int ySpeed) {
        this.x = x;
        this.y = y;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException{
        int maxY = MovablesCollection.max_Y;
        if ( ((y+ySpeed) > maxY) || ((y+ySpeed) < 0) ){
            throw new ObjectCanNotBeMovedException(x,y+ySpeed);
        }
        y += ySpeed;
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException{
        int maxY = MovablesCollection.max_Y;
        if ( ((y-ySpeed) > maxY) || ((y-ySpeed) < 0) ){
            throw new ObjectCanNotBeMovedException(x,y-ySpeed);
        }
        y -= ySpeed;
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException{
        int maxX = MovablesCollection.max_X;
        if ( ((x-xSpeed) > maxX) || ((x-xSpeed) < 0) ){
            throw new ObjectCanNotBeMovedException(x-xSpeed,y);
        }
        x -= xSpeed;
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException{
        int maxX = MovablesCollection.max_X;
        if ( ((x+xSpeed) > maxX) || ((x+xSpeed) < 0) ){
            throw new ObjectCanNotBeMovedException(x+xSpeed,y);
        }
        x += xSpeed;
    }

    @Override
    public int getXspeed() {
        return xSpeed;
    }

    @Override
    public int getYspeed() {
        return ySpeed;
    }

    @Override
    public int getCurrentXPosition() {
        return x;
    }

    @Override
    public int getCurrentYPosition() {
        return y;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Movable point with coordinates (" + x + "," + y + ")");
        return sb.toString();
    }
}

class MovableCircle implements Movable {
    int radius;
    MovablePoint center;

    public MovableCircle(int radius, MovablePoint center) {
        this.radius = radius;
        this.center = center;
    }

    @Override
    public void moveUp() throws ObjectCanNotBeMovedException {
        center.moveUp();
    }

    @Override
    public void moveDown() throws ObjectCanNotBeMovedException{
        center.moveDown();
    }

    @Override
    public void moveLeft() throws ObjectCanNotBeMovedException{
        center.moveLeft();
    }

    @Override
    public void moveRight() throws ObjectCanNotBeMovedException{
        center.moveRight();
    }


    @Override
    public int getCurrentXPosition() {
        return center.getCurrentXPosition();
    }

    @Override
    public int getCurrentYPosition() {
        return center.getCurrentYPosition();
    }

    @Override
    public int getXspeed() {
        return center.getXspeed();
    }

    @Override
    public int getYspeed() {
        return center.getYspeed();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Movable circle with center coordinates: (" + center.x + "," + center.y + ") and radius " + radius);
        return sb.toString();
    }
}

class MovablesCollection {
    Movable[] movable;
    static int max_X = 0;
    static int max_Y = 0;

    public MovablesCollection(int max_X, int max_Y) {
        MovablesCollection.max_X = max_X;
        MovablesCollection.max_Y = max_Y;

        movable = new Movable[0];
    }

    public static void setxMax(int i) {
        max_X = i;
    }

    public static void setyMax(int i) {
        max_Y = i;
    }

    public void addMovableObject(Movable m) throws MovableObjectNotFittableException {
        int x = m.getCurrentXPosition();
        int y = m.getCurrentYPosition();

        if (m instanceof MovableCircle) {
            int radius = ((MovableCircle) m).radius;
            if ((x - radius < 0 || x + radius > max_X) || (y - radius < 0 || y + radius < max_Y)) {
                throw new MovableObjectNotFittableException(x, y, ((MovableCircle) m).radius);
            }
        } else {
            if ((x < 0 && x > max_X) && (y < 0 && y > max_Y)) {
                throw new MovableObjectNotFittableException(x, y);
            }
        }


        Movable[] new_array = new Movable[movable.length + 1];

        for (int i = 0; i < movable.length; i++) {
            new_array[i] = movable[i];
        }

        new_array[movable.length] = m;
        movable = new_array;
    }

    public void moveObjectsFromTypeWithDirection(TYPE type, DIRECTION direction) {
        for (int i = 0; i < movable.length; i++) {
            // Check if object matches the requested TYPE
            boolean shouldMove = false;
            if (type == TYPE.POINT && movable[i] instanceof MovablePoint) {
                shouldMove = true;
            }
            if (type == TYPE.CIRCLE && movable[i] instanceof MovableCircle) {
                shouldMove = true;
            }

            if (shouldMove) {
                try {
                    if (direction.name().equals("RIGHT")) {
                        movable[i].moveRight();
                    }
                    if (direction.name().equals("LEFT")) {
                        movable[i].moveLeft();
                    }
                    if (direction.name().equals("UP")) {
                        movable[i].moveUp();
                    }
                    if (direction.name().equals("DOWN")) {
                        movable[i].moveDown();
                    }
                } catch (ObjectCanNotBeMovedException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

   // public void moveObjectsFromTypeWithDirection(TYPE type, DIRECTION direction) throws ObjectCanNotBeMovedException {
//        if ()
//        Movable[] objects = new Movable[movable.length];
//        for (int i = 0; i < movable.length; i++) {
//            if (movable[i] instanceof )
//        }

//        if (direction.name().equals("RIGHT")) {
//            for (int i = 0; i < movable.length; i++) {
//                  movable[i].moveRight();
//            }
//        }
//        if (direction.name().equals("LEFT")) {
//            for (int i = 0; i < movable.length; i++) {
//                movable[i].moveLeft();
//            }
//        }
//        if (direction.name().equals("UP")) {
//            for (int i = 0; i < movable.length; i++) {
//                movable[i].moveUp();
//            }
//        }
//        if (direction.name().equals("DOWN")) {
//            for (int i = 0; i < movable.length; i++) {
//                movable[i].moveDown();
//            }
//        }
//    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Collection of movable objects with size ").append(movable.length).append(":\n");
        for (int i = 0; i < movable.length; i++) {
            sb.append(movable[i]).append("\n");
        }
        return sb.toString();
    }
}

class MovableObjectNotFittableException extends Exception {
    public MovableObjectNotFittableException(int x, int y, int r) {
        super(String.format("Movable circle with center (%d,%d) and radius %d can not be fitted into the collection", x,y,r));
    }

    public MovableObjectNotFittableException(int x, int y) {
        super(String.format("Point (%d,%d) is out of bounds", x,y));
    }
}

class ObjectCanNotBeMovedException extends Exception{
    public ObjectCanNotBeMovedException(int x, int y) {
        super(String.format("Point (%d,%d) is out of bounds", x, y));
    }
}

public class CirclesTest {

    public static void main(String[] args) throws ObjectCanNotBeMovedException {

        System.out.println("===COLLECTION CONSTRUCTOR AND ADD METHOD TEST===");
        MovablesCollection collection = new MovablesCollection(100, 100);
        Scanner sc = new Scanner(System.in);
        int samples = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < samples; i++) {
            String inputLine = sc.nextLine();
            String[] parts = inputLine.split(" ");

            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            int xSpeed = Integer.parseInt(parts[3]);
            int ySpeed = Integer.parseInt(parts[4]);

            if (Integer.parseInt(parts[0]) == 0) { //point
                try {
                    collection.addMovableObject(new MovablePoint(x, y, xSpeed, ySpeed));
                } catch (MovableObjectNotFittableException e) {
                    System.out.println(e.getMessage());;
                }
            } else { //circle
                int radius = Integer.parseInt(parts[5]);
                try {
                    collection.addMovableObject(new MovableCircle(radius, new MovablePoint(x, y, xSpeed, ySpeed)));
                } catch (MovableObjectNotFittableException e) {
                    System.out.println(e.getMessage());;
                }
            }
        }
        System.out.println(collection.toString());

        System.out.println("MOVE POINTS TO THE LEFT");
        collection.moveObjectsFromTypeWithDirection(TYPE.POINT, DIRECTION.LEFT);
        System.out.println(collection.toString());

        System.out.println("MOVE CIRCLES DOWN");
        collection.moveObjectsFromTypeWithDirection(TYPE.CIRCLE, DIRECTION.DOWN);
        System.out.println(collection.toString());

        System.out.println("CHANGE X_MAX AND Y_MAX");
        MovablesCollection.setxMax(90);
        MovablesCollection.setyMax(90);

        System.out.println("MOVE POINTS TO THE RIGHT");
        collection.moveObjectsFromTypeWithDirection(TYPE.POINT, DIRECTION.RIGHT);
        System.out.println(collection.toString());

        System.out.println("MOVE CIRCLES UP");
        collection.moveObjectsFromTypeWithDirection(TYPE.CIRCLE, DIRECTION.UP);
        System.out.println(collection.toString());


    }


}

