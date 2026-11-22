public abstract class Coche {

    private String marca;
    private String modelo;
    private String matricula;
    private int cv;
    private int cc;
    private double precio;


    public Coche() {}


    public Coche(String marca, String modelo, String matricula, int cv, int cc, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.matricula = matricula;
        this.cv = cv;
        this.cc = cc;
        this.precio = precio;
    }


    public abstract void reprogramarMotor();

    @Override
    public String toString() {
        return "Marca: " + marca + " | Modelo: " + modelo + " | Matrícula: "
                + matricula + " | CV: " + cv + " | CC: " + cc + " | Precio: "
                + precio + " €";
    }


    public String getMarca()  { return marca; }
    public void setMarca(String marca)  { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo)  { this.modelo = modelo; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula){ this.matricula = matricula; }

    public int getCv()  { return cv; }
    public void setCv(int cv)   { this.cv = cv; }

    public int getCc()  { return cc; }
    public void setCc(int cc)   { this.cc = cc; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}