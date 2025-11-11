public class Lastbil extends Fordon{
    private int lastkapacitet;

    public Lastbil(String reg_nmr, String ägare, String färg, int vikt, int lastkapacitet) {
        super(reg_nmr, ägare, färg, vikt);
        this.lastkapacitet = lastkapacitet;
         if (lastkapacitet <= 0) {
            throw new IllegalArgumentException("Lastkapacitet måste vara > 0");
        }
                this.lastkapacitet = lastkapacitet;
    }
     public String toString() {
        return super.toString() + ", Lastkapacitet: " + lastkapacitet + " kg";
    }
    
}
