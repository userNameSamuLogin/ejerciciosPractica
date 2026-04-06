


package ar.com.unpaz.model;

public abstract class Vehiculo {

    private String patente;
    private String marca;
    protected double combustible;


    public Vehiculo(String patente, String marca, double combustible) {
        this.patente = patente;
        this.marca = marca;
        this.combustible = combustible;
        
    }

    public abstract void avanzar(int km);


    public String getPatente() {
        return patente;
    }
    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getCombustible() {
        return combustible;
    }
    public void setCombustible(double combustible) {
        this.combustible = combustible;
    }

    

} 