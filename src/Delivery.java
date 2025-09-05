public final class Delivery {
    private final Dimensions dimensions;
    private final int weight;
    private final String toAddress;
    private final boolean canBeFlip;
    private final String regNumber;
    private final boolean isFragile;

    public Delivery(Dimensions dimensions,
                    int weight,
                    String toAddress,
                    boolean canBeFlip,
                    String regNumber,
                    boolean isFragile) {

        this.weight = weight;
        this.toAddress = toAddress;
        this.canBeFlip = canBeFlip;
        this.regNumber = regNumber;
        this.isFragile = isFragile;
        this.dimensions = dimensions;

    }
    public Delivery withDimensions(Dimensions copyDimensions) {

        return new Delivery(copyDimensions, this.weight, this.toAddress,
                            this.canBeFlip, this.regNumber, this.isFragile);
    }
    public Delivery withWeight(int copyWeight) {

        return new Delivery(this.dimensions, copyWeight, this.toAddress,
                            this.canBeFlip, this.regNumber, this.isFragile);
    }
    public Delivery withToAddress(String copyAddress) {

        return new Delivery(this.dimensions, this.weight, copyAddress,
                            this.canBeFlip, this.regNumber, this.isFragile);
    }
    public int getWeight() {
        return weight;
    }
    public String getToAddress() {
        return toAddress;
    }
    public String getRegNumber() {
        return regNumber;
    }
    public Dimensions getDimensions() {
        return dimensions;
    }
    public boolean isCanBeFlip() {
        return canBeFlip;
    }
    public boolean isFragile() {
        return isFragile;
    }

     @Override
     public String toString() {
         Dimensions d = dimensions;
         return String.format(
                 "Груз [номер: %s, вес: %d кг, адрес: %s, " +
                         "габариты: %.1f×%.1f×%.1f см, " +
                         "объём: %.1f см³, хрупкий: %s, " +
                         "переворот: %s]",
                         regNumber,
                         weight,
                         toAddress,
                         d.getWidth(), d.getLength(), d.getHeight(),
                         d.calculateVolume(),
                         isFragile ? "да" : "нет",
                         canBeFlip ? "разрешён" : "запрещён"
         );
     }
}
