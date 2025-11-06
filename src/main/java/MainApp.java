import java.awt.*;
import java.util.Scanner;

public class MainApp {
    static Turtle turtle;
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("Enter the width of the World Canvas:");
        int width = scanner.nextInt();

        System.out.println("Enter height of the World Canvas:");
        int height = scanner.nextInt();
        World world = new World(width, height);
        turtle = new Turtle(world, -width / 2.0, -height / 2.0);
        double widthSquared = Math.pow(width, 2);
        double heightSquared = Math.pow(height, 2);
        double hypotenuse = Math.sqrt(widthSquared + heightSquared);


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

        System.out.println("Which shape? 1.Square, 2.Circle, 3.Triangle: ");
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
        System.out.println("What is the border width?");
        int userChoiceBorder = scanner.nextInt();
        scanner.nextLine();

        System.out.println("What is the border color?(red/blue/green/black)");
        String colorName = scanner.nextLine();

        System.out.println("What is the location of the shape x?");
        double x = scanner.nextDouble();

        System.out.println("What is the location of y");
        double y = scanner.nextDouble();

        turtle.penUp();
        turtle.goTo(x,y);
        turtle.turnRight(90);

        turtle.setPenWidth(userChoiceBorder);
        turtle.setColor(parse(colorName);

        turtle.turnRight(45);
        double hypotenuse = 0;
        turtle.forward(hypotenuse);


        turtle.penDown();
        turtle.forward(hypotenuse);

    }

    private static void triangle() {
        System.out.println("What is the border width?");
        int userChoiceBorder = scanner.nextInt();
        scanner.nextLine();
        System.out.println("What is the border color?");
        String userChoiceColor = scanner.nextLine();
        System.out.println("What is the location of the shape x?");
        double x = scanner.nextDouble();
        System.out.println("What is the location of the shape y");
        double y = scanner.nextDouble();
        }



    private static void circle() {
        System.out.println("What is the radius?");
        double userChoice = scanner.nextDouble();
        System.out.println("What is the border width?");
        int userChoiceBorder = scanner.nextInt();
        scanner.nextLine();
        System.out.println("What is the border color?");
        String userChoiceColor = scanner.nextLine();
        System.out.println("What is the location of the shape x?");
        Double x = scanner.nextDouble();
        System.out.println("What is the location of the shape y");
        double y = scanner.nextDouble();
        
    }
    }

