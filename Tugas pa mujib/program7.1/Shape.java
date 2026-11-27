public class Shape {
    private int numSides;
    private boolean regular;

    // Constructor 1: tanpa parameter (default)
    public Shape() {
        this.numSides = 3;
        this.regular = false;
    }

    // Constructor 2: dengan parameter
    public Shape(int numSides, boolean regular) {
        this.numSides = numSides;
        this.regular = regular;
    }

    public int getNumSides() {
        return numSides;
    }

    public void setNumSides(int numSides) {
        this.numSides = numSides;
    }

    public boolean isRegular() {
        return regular;
    }

    public void setRegular(boolean regular) {
        this.regular = regular;
    }

    @Override
    public String toString() {
        return "Shape [numSides=" + numSides + ", regular=" + regular + "]";
    }
}