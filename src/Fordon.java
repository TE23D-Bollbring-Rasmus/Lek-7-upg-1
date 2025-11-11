public class Fordon {
    protected String reg_nmr;
    protected String ägare;
    protected String färg;
    protected int vikt;
    
    public Fordon(String reg_nmr, String agare, String färg, int vikt) {
        this.reg_nmr = reg_nmr;
        this.ägare = agare;
        this.färg = färg;
        this.vikt = vikt;
    }

    public String getReg_nmr() {
        return reg_nmr;
    }

    public String getAgare() {
        return ägare;
    }

    public String getFärg() {
        return färg;
    }

    public int getVikt() {
        return vikt;
    }

    public void setReg_nmr(String reg_nmr) {
        this.reg_nmr = reg_nmr;
    }
    public String toString() {
        return "RegNr: " + reg_nmr + ", Ägare: " + ägare + ", Färg: " + färg + ", Vikt: " + vikt + " kg";
    }
}
