import java.util.Arrays;

import aggregation.Pneud;
import aggregation.Voiture;
import composition.Livre;


public class App {
    public static void main(String[] args) throws Exception {
        Livre livre=new Livre();
        
         var pneus=Arrays.asList(new Pneud()).toArray();
         Voiture  voiture=new Voiture((Pneud[])pneus);
        
    }
}
