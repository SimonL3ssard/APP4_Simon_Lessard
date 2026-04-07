package APP;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import electrique.*;

import com.fasterxml.jackson.databind.JsonNode;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class CircuitBuilder {

    public CircuitBuilder(){

    }
   public Composant construireCircuit(String cheminFichier) {
       ObjectMapper mapper = new ObjectMapper();
       Composant composant = null;
       try {

           JsonNode donneesEquipe = mapper.readTree(new File(cheminFichier));
          for(JsonNode noeudComposante: donneesEquipe){

     composant =   lireComposante(noeudComposante) ;
          }

       } catch (IOException e) {
           throw new RuntimeException(e);
       }
  return composant ;
      
   }

       private Composant lireComposante(JsonNode node ){
        String type = node.get("type").asText();
        if ("parallele".equals(type)){
            List<Composant> ListMere = new ArrayList<>();
            for (JsonNode composantNode: node.get("composants")){
                ListMere.add(lireComposante(composantNode));
            }
            return new CircuitParallele(ListMere);
        }

        if ("serie".equals(type)){
            List<Composant> ListMere = new ArrayList<>();
            for (JsonNode composantNode: node.get("composants")){
                ListMere.add(lireComposante(composantNode));
            }
            return new CircuitSerie(ListMere);

        }


            return new Resistance (node.get("valeur").asDouble());
        }

    }

