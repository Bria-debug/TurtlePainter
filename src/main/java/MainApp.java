import java.awt.*;
import java.util.Scanner;

public class MainApp { static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("Enter the width of the World Canvas:");
        int width = scanner.nextInt();

        System.out.println("Enter height of the World Canvas:");
        int height = scanner.nextInt();
        World world = new World(width, height);
        Turtle turtle = new Turtle(world, -width / 2, -height / 2);
        double widthSquared = Math.pow(width, 2);
        double heightSquared = Math.pow(height, 2);
        double hypotenuse = Math.sqrt(widthSquared + heightSquared);


        turtle.setPenWidth(3);
        turtle.setColor(Color.GREEN);

        turtle.turnRight(45);
        turtle.forward(hypotenuse);

        turtle.penUp();
        turtle.goTo(100, 100);
        turtle.turnRight(90);

        turtle.penDown();
        turtle.forward(hypotenuse);
        do {
            homeMenuScreen();

            System.out.println("Choose a number of your choice: ");
            int userChoice = scanner.nextInt();
            scanner.nextLine();

            switch (userChoice) {
                case 1 -> AddShape();
                case 2 -> SaveImage();
                case 0 -> System.exit(0);
                default -> {
                    System.out.println("Invalid option entered, please try again...");
                }
            }
        } while (true);


        // This starter code to get you familiar with how
        // the TurtleLogo application works

        // The world is your canvas

        // calculate the hypotenuse (diagonal)
        // a2 + b2 = c2

    }

    private static void SaveImage() {

    }

    private static void AddShape() {

        System.out.println("Which shape? 1.Square 2.Circle 3.Triangle: ");
        int userChoice = scanner.nextInt();
        scanner.nextLine();

        switch (userChoice) {
            case 1 -> square();
            case 2 -> circle();
            case 3 -> triangle();


        }

    }public static void homeMenuScreen() {
        System.out.println("=== Turtle Drawing Menu  ===");
        System.out.println("1 - Add shape");
        System.out.println("2 - Save image");
        System.out.println("0 - Exit");

    }


    private static void square() {
    }

    private static void triangle() {
    }

    private static void circle() {
        System.out.println("What is the radius?");
        double userChoice = scanner.nextDouble();
    }
    }

