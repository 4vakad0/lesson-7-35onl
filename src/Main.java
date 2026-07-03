//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Shape[] shapes = new Shape[5];

        shapes[0] = new Triangle(3,3,3);
        shapes[1] = new Circle(3);
        shapes[2] = new Circle(4);
        shapes[3] = new Rectangle(3,3);
        shapes[4] = new Triangle(2,2,2);

        double totalPerimetr = 0.0;

        for(int i = 0; i < shapes.length; i++){
            Shape s = shapes[i];
            double p;
            p = s.getPerimeter();
            totalPerimetr += p;
            System.out.println((i + 1) + ". " + s + " → периметр = " + String.format("%.2f", p));
        }
        System.out.println("Total perimetr: " + totalPerimetr);




    }
}