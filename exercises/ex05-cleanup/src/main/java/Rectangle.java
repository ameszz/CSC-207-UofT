public class Rectangle {

    private double width;
    private double height;

    public Rectangle(double w, double h){
        this.width=w;
        this.height=h;
    }

    public double area(){
        return width*height;
    }

    /**
     * Scales both dimensions of the rectangle by the given factor.
     *
     * @param factor the amount by which to scale the width and height
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Checks whether this rectangle has a larger area than another rectangle.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a larger area, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
