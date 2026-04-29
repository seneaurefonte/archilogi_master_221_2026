package composition;

import java.util.ArrayList;
import java.util.List;

public class Livre {
    private int id;
    private String nomLivre;
    List<Page> pages=new ArrayList<>();
    public Livre() {
         pages.add(new Page(1));
         pages.add(new Page(2));
    }

    

}
