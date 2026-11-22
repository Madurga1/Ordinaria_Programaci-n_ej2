public class Deportivo extends Coche {

    private int par;
    public Deportivo() {}

    public Deportivo(String marca, String modelo, String matricula,
                     int cv, int cc, double precio, int par) {
        super(marca, modelo, matricula, cv, cc, precio);
        this.par = par;
    }


    @Override
    public void reprogramarMotor() {
        int nuevosCv = (int) (getCv() * 1.25);
        setCv(nuevosCv);
    }


    @Override
    public String toString() {
        return super.toString() + " | Par: " + par + " Nm | Tipo: Deportivo";
    }

    public int getPar()  { return par; }
    public void setPar(int par) { this.par = par; }
}