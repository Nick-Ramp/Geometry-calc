import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        IO.println("enter length of rectangle");
        int length = scanner.nextInt();

        IO.println("enter width of rectangle");
        int width = scanner.nextInt();

        IO.println("the area is " + MathUtils.area(length,width));

        IO.println("enter radius of sphere for volume calculation");
        int radius = scanner.nextInt();
        IO.println("the volume of the sphere is " + MathUtils.sphereVolume(radius));
    }
}