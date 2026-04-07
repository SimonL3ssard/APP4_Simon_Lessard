package electrique;

import java.util.List;

public abstract class Circuit extends Composant {
   protected List<Composant> ListEnfant ;
    private final List<Composant> ListMere = ListEnfant;

    public  Circuit(List<Composant> ListEnfant){
setListEnfant(ListEnfant);
    }

    public List<Composant> getListEnfant() {
        return ListEnfant;
    }

    public void setListEnfant(List<Composant> listEnfant) {
        ListEnfant = listEnfant;
    }
}
