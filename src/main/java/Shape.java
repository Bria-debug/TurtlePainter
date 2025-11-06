import java.awt.*;

public abstract class Shape {
private Turtle turtle;
private Point location;
private Color color;
private int border;

    public Shape(Turtle turtle, Point location, Color color, int border) {
        this.turtle = turtle;
        this.location = location;
        this.color = color;
        this.border = border;
    }

    public Turtle getTurtle() {
        return turtle;
    }


    public void setTurtle(Turtle turtle) {
        this.turtle = turtle;
    }

    public Point getPoint() {
        return location;
    }

    public void setPoint(Point point) {
        this.location = point;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public int getBorder() {
        return border;
    }

    public void setBorder(int border) {
        this.border = border;
    }

    public abstract void paint();



}
