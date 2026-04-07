package electrique;

import java.util.List;

public class CircuitParallele extends Circuit{

    public CircuitParallele(List<Composant> ListMere) {
        super(ListMere);
    }
  public  double  calculerResistance(){
double  resistanceTotal =0;
        for (Composant ListMere : ListEnfant){

    resistanceTotal+=Math.pow( ListMere.calculerResistance(),-1);

}

        return Math.pow(resistanceTotal,-1);

}

}
