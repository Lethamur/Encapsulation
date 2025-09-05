public final class Dimensions {
    private final double width;
    private final double length;
    private final double height;
    private double volume;

    public Dimensions(double width,
                      double length,
                      double height) {

        this.width = width;
        this.length = length;
        this.height = height;

    }
    public double getLength() {
        return length;
    }
    public double getWidth() {
        return width;
    }
    public double getHeight() {
        return height;
    }
    public double calculateVolume() {
        return width * length * height;
    }

    @Override
    public String toString() {
        return String.format("Dimensions{%.1f×%.1f×%.1f, объём=%.1f}",
                width, length, height, calculateVolume());
    }

}
