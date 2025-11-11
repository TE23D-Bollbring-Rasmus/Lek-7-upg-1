public class Bil extends Fordon {
    private int sittplatser;

    public Bil(String reg_nmr, String agare, String färg, int vikt, int sittplatser) {
        super(reg_nmr, agare, färg, vikt);
        this.sittplatser = sittplatser;
        if (sittplatser <= 0) {
            throw new IllegalArgumentException("Antal sittplatser måste vara > 0");
        }
        this.sittplatser = sittplatser;
    }
    public String toString() {
        return super.toString() + ", Sittplatser: " + sittplatser;
    }
}
