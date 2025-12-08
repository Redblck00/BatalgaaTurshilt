package lab14.sict.must.edu.mn;

public class Division {

    public double divide(final double a, final double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
}
