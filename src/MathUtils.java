public class MathUtils {
    static float pi = 3.14f;
    public static int area(int length, int width){
        return length * width;
    }
    public static int cubeVolume(int length,int width, int height){
        return length * width * height;
    }
    public static double sphereVolume(int radius){
        return ((double) 4 /3) * pi * Math.pow(radius,3);
    }
    public static double cylinderVolume(int radius, int height){
        return pi * Math.pow(radius, 2) * height;
    }
}
