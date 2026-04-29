package layered;

public class App {
    public static void main(String[] args) {
        ServiceAdd serviceAdd=new ServiceAdd();
        serviceAdd.addInteger(12);

        ServiceList serviceList=new ServiceList();
        var listInteger= serviceList.getIntegers();
        listInteger.forEach(System.out::println);
    }
}
