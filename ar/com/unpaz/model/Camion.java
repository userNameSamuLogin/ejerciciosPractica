


package ar.com.unpaz.model;

public class Camion extends Vehiculo {

    

    public Camion(String patente, String marca, double combustible) {
        super(patente, marca, combustible);
    }

    @Override
    public void avanzar(int km) {
        double consumo = km / 4;
        if (this.combustible >= consumo) { 
            this.combustible -= consumo;
            System.out.println("El camion avanzo " + km + " en total.");

        } else {
            System.out.println("El comsbustible es insuficiente.");
        }
    }
}