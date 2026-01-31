package CarTest;

import javax.print.DocFlavor;
import java.util.*;
import java.util.stream.Collectors;

class CompareCarsAscending implements Comparator<Car>{

    @Override
    public int compare(Car car1, Car car2) {
        if (car1.getPrice() == car2.getPrice()){
            return Float.compare(car1.getPower(), car2.getPower());
        }
        else{
            return Integer.compare(car1.getPrice(), car2.getPrice());
        }
    }
}
class CompareCarsDescending implements Comparator<Car>{

    @Override
    public int compare(Car car1, Car car2) {
        if (car1.getPrice() == car2.getPrice()){
            return Float.compare(car2.getPower(), car1.getPower());
        }
        else{
            return Integer.compare(car2.getPrice(), car1.getPrice());
        }
    }
}

class CompareCarsModel implements Comparator<Car>{
    @Override
    public int compare(Car car1, Car car2) {
        return car1.getModel().compareToIgnoreCase(car2.getModel());
    }
}

class Car{

    private String manufacturer;
    private String model;
    private int price;
    private float power;

    public  Car(String manufacturer, String model, int price, float power){
        this.manufacturer = manufacturer;
        this.model = model;
        this.price = price;
        this.power = power;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public String getModel() {
        return model;
    }

    public int getPrice() {
        return price;
    }

    public float getPower() {
        return power;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.manufacturer + " " + this.model + " (" + (int)this.power + "KW) " + this.price);
        return sb.toString();
    }
}

class CarCollection{
    List<Car> cars;
    public CarCollection(){
        cars = new ArrayList<>();
    }

    public void addCar(Car car){
        cars.add(car);
    }

    public void sortByPrice(boolean ascending){
        if (ascending){
            cars.sort(new CompareCarsAscending());
        }
        else{
            cars.sort(new CompareCarsDescending());
        }
    }

    public List<Car> filterByManufacturer(String manufacturer){
            List<Car> lista;

            lista = cars
                    .stream()
                    .filter(car -> car.getManufacturer().equalsIgnoreCase(manufacturer))
                    .collect(Collectors.toList());

            lista.sort(new CompareCarsModel());
            return lista;
    }

    public List<Car> getList(){
        return cars;
    }
}

public class CarTest {
    public static void main(String[] args) {
        CarCollection carCollection = new CarCollection();
        String manufacturer = fillCollection(carCollection);
        carCollection.sortByPrice(true);
        System.out.println("=== Sorted By Price ASC ===");
        print(carCollection.getList());
        carCollection.sortByPrice(false);
        System.out.println("=== Sorted By Price DESC ===");
        print(carCollection.getList());
        System.out.printf("=== Filtered By Manufacturer: %s ===\n", manufacturer);
        List<Car> result = carCollection.filterByManufacturer(manufacturer);
        print(result);
    }

    static void print(List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c);
        }
    }

    static String fillCollection(CarCollection cc) {
        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            if(parts.length < 4) return parts[0];
            Car car = new Car(parts[0], parts[1], Integer.parseInt(parts[2]),
                    Float.parseFloat(parts[3]));
            cc.addCar(car);
        }
        scanner.close();
        return "";
    }
}


// vashiot kod ovde