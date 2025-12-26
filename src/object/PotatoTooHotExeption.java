package object;

public class PotatoTooHotExeption extends RuntimeException {
    private final double temp;
    public PotatoTooHotExeption(double temp) {
        super();
        this.temp = temp;
    }

    @Override
    public String getMessage() {
        return "картошка слишком горячая: " + Math.round(temp) + " градус";
    }
}
