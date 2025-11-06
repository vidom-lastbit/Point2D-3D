package src;

public class TestPoint2D {
    public static void main(String[] args) {
        
        Point2D p1 = new Point2D();
        System.out.println("p1: " + p1); 
        Point2D p2 = new Point2D(1.5f, 2.5f);
        System.out.println("p2: " + p2);

        p1.setX(3.0f);
        p1.setY(4.0f);
        System.out.println("p1 sau khi set: " + p1);
        System.out.println("p2.getX(): " + p2.getX()); 
        System.out.println("p2.getY(): " + p2.getY());

        p2.setXY(5.5f, 6.5f);
        System.out.println("p2 sau khi setXY: " + p2); 

        float[] xy = p2.getXY();
        System.out.println("p2 getXY(): [" + xy[0] + ", " + xy[1] + "]"); 
    }
}