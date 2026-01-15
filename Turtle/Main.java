import java.awt.Color;

public class Main {
  public static void main(String[] args) {  
    World world = new World(800, 800); 

    Turtle turtle1 = new Turtle(200, 200, world);
    Turtle turtle2 = new Turtle(600, 200, world);
    Turtle turtle3 = new Turtle(200, 600, world);
    Turtle turtle4 = new Turtle(600, 600, world);

    turtle1.setName("Bob");
    turtle2.setName("Jeff");
    turtle3.setName("Joe");
    turtle4.setName("Jane");

    turtle1.setColor(Color.red);
    turtle2.setColor(Color.green);
    turtle3.setColor(Color.blue);
    turtle4.setColor(Color.yellow);

    turtle1.setWidth(10);
    turtle1.setHeight(10);
    turtle2.setWidth(30);
    turtle2.setHeight(30);
    turtle3.setWidth(60);
    turtle3.setHeight(60);
    turtle4.setWidth(100);
    turtle4.setHeight(100);

    turtle1.setPenColor(Color.green);
    turtle2.setPenColor(Color.blue);
    turtle3.setPenColor(Color.yellow);
    turtle4.setPenColor(Color.red);

    turtle1.setPenWidth(5);
    turtle2.setPenWidth(10);
    turtle3.setPenWidth(20);
    turtle4.setPenWidth(1);

    turtle1.drawPolygon(6, 50);
    turtle2.drawLetterE(50);
    turtle3.drawAsterisk(8, 50);
    turtle4.drawHashtag(50);

    printTurtleInfo(turtle1, 1, "Hexagon");
    printTurtleInfo(turtle2, 2, "Letter E");
    printTurtleInfo(turtle3, 3, "Asterisk");
    printTurtleInfo(turtle4, 4, "Hashtag");
  }

  private static void printTurtleInfo(Turtle turtle, int turtleNumber, String shapeDrawn) {
    System.out.println();
    System.out.println("--- Turtle " + turtleNumber + " ---");
    System.out.println("Name: " + turtle.getName());
    System.out.println("Color: " + turtle.getBodyColor());
    System.out.println("Shape Drawn: " + shapeDrawn);
    System.out.println("Distance from (0, 0): " + turtle.getDistance(0, 0));
  }
}
