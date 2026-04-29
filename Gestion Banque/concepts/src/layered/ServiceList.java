package layered;

import java.util.List;

public class ServiceList {
     private Repository repository;

     public ServiceList() {
        repository=new Repository();
     }

     public List<Integer> getIntegers(){
      return repository.getlIntegers();
     }
     
}
