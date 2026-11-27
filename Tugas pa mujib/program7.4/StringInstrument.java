public class StringInstrument extends Instrument {
    private int numStrings;

    public StringInstrument(double price, int numInStock, boolean onSale, int numStrings) {
        super(price, numInStock, onSale);
        this.numStrings = numStrings;
    }

    public int getNumStrings() {
        return numStrings;
    }

    public void setNumStrings(int numStrings) {
        this.numStrings = numStrings;
    }
}