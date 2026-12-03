/*
 * Program     : Geometric Shape Polymorphism Demonstration
 * Description : Models Circle, Rectangle, and Triangle using an abstract GeometricFigure
 *               hierarchy to compute areas and perimeters dynamically through runtime
 *               polymorphism based on interactive user dimensions.
 * Author      : Ashish Srivastava
 * Date        : 09/10/2026
 */
package main.java.encapsulationpolymorphismabstractioninterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShapePolymorphismDemo {

    // Abstract base class defining the common contract for all 2D geometric shapes
    static abstract class GeometricFigure {
        private final String figureLabel;
        private final String fillColor;

        // Initializes shape label and color metadata
        protected GeometricFigure(String figureLabel, String fillColor) {
            this.figureLabel = figureLabel;
            this.fillColor = fillColor;
        }

        public String getFigureLabel() {
            return figureLabel;
        }

        public String getFillColor() {
            return fillColor;
        }

        // Abstract measurement methods overridden by each concrete shape
        public abstract double calculateArea();

        public abstract double calculatePerimeter();

        // Prints formatted area and perimeter details using polymorphic dispatch
        public void renderSummary() {
            System.out.println("---------------------------------------");
            System.out.println("Shape     : " + figureLabel);
            System.out.println("Color     : " + fillColor);
            System.out.printf("Area      : %.2f sq units%n", calculateArea());
            System.out.printf("Perimeter : %.2f units%n", calculatePerimeter());
        }
    }

    // Concrete Circle class defined by its radius
    static class CircleFigure extends GeometricFigure {
        private final double radius;

        public CircleFigure(String fillColor, double radius) {
            super("Circle", fillColor);
            this.radius = radius;
        }

        @Override
        public double calculateArea() {
            // Area of circle = pi * r^2
            return Math.PI * radius * radius;
        }

        @Override
        public double calculatePerimeter() {
            // Circumference of circle = 2 * pi * r
            return 2.0 * Math.PI * radius;
        }
    }

    // Concrete Rectangle class defined by width and height
    static class RectangleFigure extends GeometricFigure {
        private final double width;
        private final double height;

        public RectangleFigure(String fillColor, double width, double height) {
            super("Rectangle", fillColor);
            this.width = width;
            this.height = height;
        }

        @Override
        public double calculateArea() {
            // Area of rectangle = width * height
            return width * height;
        }

        @Override
        public double calculatePerimeter() {
            // Perimeter of rectangle = 2 * (width + height)
            return 2.0 * (width + height);
        }
    }

    // Concrete Triangle class defined by three side lengths using Heron's formula
    static class TriangleFigure extends GeometricFigure {
        private final double sideA;
        private final double sideB;
        private final double sideC;

        public TriangleFigure(String fillColor, double sideA, double sideB, double sideC) {
            super("Triangle", fillColor);
            this.sideA = sideA;
            this.sideB = sideB;
            this.sideC = sideC;
        }

        @Override
        public double calculateArea() {
            // Compute semi-perimeter and apply Heron's formula safely
            double semiPerimeter = calculatePerimeter() / 2.0;
            double radicand = semiPerimeter * (semiPerimeter - sideA)
                    * (semiPerimeter - sideB) * (semiPerimeter - sideC);
            return radicand > 0 ? Math.sqrt(radicand) : 0.0;
        }

        @Override
        public double calculatePerimeter() {
            // Sum of all three sides
            return sideA + sideB + sideC;
        }
    }

    // Validates whether three lengths satisfy the triangle inequality theorem
    private static boolean isValidTriangle(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 && (a + b > c) && (a + c > b) && (b + c > a);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<GeometricFigure> canvasShapes = new ArrayList<>();

        System.out.println("=== 2D Geometry Calculator (Polymorphism Demo) ===");
        System.out.print("Enter the number of shapes to evaluate: ");
        int shapeCount = scanner.nextInt();
        scanner.nextLine();

        // Prompt user to define each shape and store it via base class reference
        for (int i = 1; i <= shapeCount; i++) {
            System.out.println("\nShape #" + i);
            System.out.print("Choose shape (1 = Circle, 2 = Rectangle, 3 = Triangle): ");
            int option = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter shape color: ");
            String color = scanner.nextLine().trim();

            if (option == 1) {
                System.out.print("Enter radius: ");
                double r = scanner.nextDouble();
                scanner.nextLine();
                canvasShapes.add(new CircleFigure(color, r));
            } else if (option == 2) {
                System.out.print("Enter width: ");
                double w = scanner.nextDouble();
                System.out.print("Enter height: ");
                double h = scanner.nextDouble();
                scanner.nextLine();
                canvasShapes.add(new RectangleFigure(color, w, h));
            } else {
                System.out.print("Enter side A: ");
                double a = scanner.nextDouble();
                System.out.print("Enter side B: ");
                double b = scanner.nextDouble();
                System.out.print("Enter side C: ");
                double c = scanner.nextDouble();
                scanner.nextLine();
                // Verify triangle validity before adding to list
                if (isValidTriangle(a, b, c)) {
                    canvasShapes.add(new TriangleFigure(color, a, b, c));
                } else {
                    System.out.println("Invalid triangle sides! Skipping this shape.");
                }
            }
        }

        double aggregateArea = 0.0;
        System.out.println("\n============= SHAPE METRICS REPORT =============");
        // Dynamically resolve area and perimeter for every collected shape
        for (GeometricFigure shape : canvasShapes) {
            shape.renderSummary();
            aggregateArea += shape.calculateArea();
        }

        System.out.println("================================================");
        System.out.printf("Combined Canvas Area: %.2f sq units%n", aggregateArea);
        scanner.close();
    }
}
