package layered;

public class ServiceAdd {
    private Repository repository;

     public ServiceAdd() {
        repository=new Repository();
     }

     public void  addInteger(int nombre){
        repository.getlIntegers().add(Integer.valueOf(nombre));
     }
}
