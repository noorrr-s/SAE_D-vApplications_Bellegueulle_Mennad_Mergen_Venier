public class Exemple {
    private String string;
    private int integer;
    public boolean bool;

    public Exemple(String string, int integer) {
        this.string = string;
        this.integer = integer;
    }

    public Exemple(String string) {
        this.string = string;
    }

    public void afficherString() {
    }

    private int calculerInt() {
        return integer;
    }

    public String getString() {
        return string;
    }
}
