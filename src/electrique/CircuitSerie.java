package electrique;

import java.util.List;

public class CircuitSerie extends Circuit{

    public CircuitSerie(List<Composant> ListMere){
        super(ListMere);

    }

    public  double calculerResistance() {
      double resistanceTotal =0;
        for (int i = 0; i < ListEnfant.size(); i++) {
         resistanceTotal +=  ListEnfant.get(i).calculerResistance();
        }
   return resistanceTotal;

}}