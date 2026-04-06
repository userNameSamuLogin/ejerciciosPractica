

package ar.com.unpaz.model;

public class Auto extends Vehiculo {


    public Auto(String patente, String marca, double combustible) {
        super(patente, marca, combustible);

    }

    @Override
    public void avanzar(int km){
        double consumo = km / 10.0;
        if (this.combustible >= consumo) {
            this.combustible -= consumo;
            System.out.println("EL vehiculo avanzo " + km + " en total");
        } else {
            System.out.println("Combustible insufiiente para el vehiculo");
        }
    }
}