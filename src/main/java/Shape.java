import java.awt.*;

public abstract class Shape {
private Turtle turtle;
private Point point;
private Color color;
private int width;


    public Turtle getTurtle() {
        return turtle;
    }


    public void setTurtle(Turtle turtle) {
        this.turtle = turtle;
    }

    public Point getPoint() {
        return point;
    }

    public void setPoint(Point point) {
        this.point = point;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}
