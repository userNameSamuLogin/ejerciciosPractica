

package ar.com.unpaz.principal;


import java.util.List;
import java.util.ArrayList;

import ar.com.unpaz.model.*;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Hola mundo!!!!");

        Vehiculo m1 = new Moto("AB678RT", "Suzuki", 80);

        Vehiculo cam1 = new Camion("AF678OP", "CHEVROLET", 200);

        Vehiculo au1 = new Auto("OMN", "RENAULT", 800);

        List<Vehiculo> vehiculo = new ArrayList<Vehiculo>();
        vehiculo.add(m1);
        vehiculo.add(cam1);
        vehiculo.add(au1);

        for (Vehiculo v : vehiculo) {
            int paraAvanzar = 100;
            v.avanzar(paraAvanzar);
            
            System.out.println("vehiculo con patente: " + v.getPatente());
            System.out.println("Marca: " + v.getMarca());
            System.out.println("Combustible: "+ v.getCombustible());
        
            System.out.println("_________________________");

            
        }

    }
}