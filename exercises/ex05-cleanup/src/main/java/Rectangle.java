/**
 * A rectangle with a width and a height, measured in the same unit
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given width and height
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }

    /**
     * Return the area of the rectangle
     * @return the area of the rectangle
     */
    public double area(){
        return width*height;
    }

    /**
     * scales the rectangle by multiplying the width and height by a factor
     * @param factor the factor used to multiply the width and height
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     *Returns if this rectangle formed is larger than other rectangles
     * @param other other rectangles compared with
     * @return if this rectangle is larger
     */
    public boolean isLargerThan(Rectangle other){
        if(area() > other.area())
            return true;
        else
            return false;
    }
}
