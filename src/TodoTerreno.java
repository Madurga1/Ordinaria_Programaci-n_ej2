public class TodoTerreno extends Coche {

    private int traccion;


    public TodoTerreno() {}


    public TodoTerreno(String marca, String modelo, String matricula,
                       int cv, int cc, double precio, int traccion) {
        super(marca, modelo, matricula, cv, cc, precio);
        this.traccion = traccion;
    }
    @Override
    public void reprogramarMotor() {
        int nuevosCv = (int) (getCv() * 1.10);
        setCv(nuevosCv);
    }

    @Override
    public String toString() {
        return super.toString() + " | Tracción: " + traccion + "x" + traccion + " | Tipo: Todoterreno";
    }

    public int getTraccion()  { return traccion; }
    public void setTraccion(int traccion) { this.traccion = traccion; }
}