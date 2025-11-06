package src;

public class TestPoint3D {
    public static void main(String[] args) {
        
        Point3D p3d_1 = new Point3D();
        System.out.println("p3d_1: " + p3d_1); 
        Point3D p3d_2 = new Point3D(1.1f, 2.2f, 3.3f);
        System.out.println("p3d_2: " + p3d_2); 

        p3d_1.setX(4.0f); 
        p3d_1.setY(5.0f); 
        p3d_1.setZ(6.0f); 
        System.out.println("p3d_1 sau khi set: " + p3d_1);

        System.out.println("p3d_2.getX(): " + p3d_2.getX());
        System.out.println("p3d_2.getY(): " + p3d_2.getY());
        System.out.println("p3d_2.getZ(): " + p3d_2.getZ());

        p3d_2.setXYZ(7.7f, 8.8f, 9.9f);
        System.out.println("p3d_2 sau khi setXYZ: " + p3d_2);

        float[] xyz = p3d_2.getXYZ();
        System.out.println("p3d_2 getXYZ(): [" + xyz[0] + ", " + xyz[1] + ", " + xyz[2] + "]");
   
    }
}
