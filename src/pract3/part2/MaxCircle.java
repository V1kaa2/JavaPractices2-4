package pract3.part2;

public class MaxCircle {
    public static void main(String[] args) {

        Circle[] circles = new Circle[5];

        for (int i = 0; i < circles.length; i++) {
            circles[i] = new Circle(Math.random() * 100);
        }

        Circle max = circles[0];

        for (int i = 0; i < circles.length; i++) {

            System.out.println("Radius: " + circles[i].radius
                    + " Area: " + circles[i].getArea());

            if (circles[i].getArea() > max.getArea()) {
                max = circles[i];
            }
        }

        System.out.println("Maximum area: " + max.getArea());
        System.out.println("Radius: " + max.radius);
    }
}
