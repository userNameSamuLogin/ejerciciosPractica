

package ar.com.unpaz.model;

public class Moto extends Vehiculo {


    public Moto(String patente, String marca, double combustible) {
        super(patente, marca, combustible);
    }

    @Override
    public void avanzar(int km) {
        double consumo = km / 20;
        if (this.combustible >= consumo) {
            this.combustible -= consumo;
            System.out.print("El vehiculo avanzo " + km + " total-");
        } else {
            System.out.println("Combustible insuficiente.");
        }
    }
}