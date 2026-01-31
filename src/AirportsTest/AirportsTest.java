package AirportsTest;
import java.util.*;

class Airport{
    private String name;
    private String country;
    private String code;
    private int passengers;
    List<Flight> flights;

    public Airport(String name, String country, String code, int passengers) {
        this.name = name;
        this.country = country;
        this.code = code;
        this.passengers = passengers;
        flights = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getCode() {
        return code;
    }

    public int getPassengers() {
        return passengers;
    }

    public List<Flight> getFlights() {
        return flights;
    }
}

class compareLex implements Comparator<Flight>{
    @Override
    public int compare(Flight flight1, Flight flight2) {
        return flight1.getTo().compareToIgnoreCase(flight2.getTo());
    }
}

class compareTime implements Comparator<Flight>{
    @Override
    public int compare(Flight flight1, Flight flight2) {
        return Integer.compare(flight1.getTime(), flight2.getTime());
    }
}

class Flight{

    private String from;
    private String to;
    private int time;
    private int duration;

    public Flight(String from, String to, int time, int duration) {
        this.from = from;
        this.to = to;
        this.time = time;
        this.duration = duration;
    }

    public String getFrom() {return from;}
    public String getTo() {return to;}
    public int getTime() {return time;}
    public int getDuration() {return duration;}

}

class Airports{
    List<Airport> airports;
    List<Flight> flights;

    public Airports(){
        airports = new ArrayList<>();
        flights = new ArrayList<>();
    }

    public void addAirport(String name, String country, String code, int passengers){
        Airport airport = new Airport(name, country, code, passengers);
        airports.add(airport);
    }

    public void addFlights(String from, String to, int time, int duration){
        Flight flight = new Flight(from, to, time, duration);
        flights.add(flight);
        for (Airport a : airports){
            if (Objects.equals(a.getCode(), from)  || Objects.equals(a.getCode(), to)){
                a.getFlights().add(flight);
            }
        }
    }

    public void showFlightsFromAirport(String code){
        Airport airport = null;
        for (Airport a : airports){
            if (Objects.equals(a.getCode(), code)){
                airport = a;
                break;
            }
        }

        List<Flight> flightList = Objects.requireNonNull(airport).getFlights();
        flightList.sort(new compareLex().thenComparing(new compareTime()));

        System.out.println(airport.getName() + " (" + airport.getCode() + ")");
        System.out.println(airport.getCountry());
        System.out.println(airport.getPassengers());
        int index = 1;
        for (int i = 0; i < flightList.size(); i++) {
            if (Objects.equals(flightList.get(i).getFrom(), airport.getCode())){
                System.out.println((index++) + ". " + flightList.get(i).getFrom() + "-" + flightList.get(i).getTo() + " " + "DURATION");
            }
             }
    }

    public void showDirectFlightsFromTo(String from, String to){
        int flag = 0;
        for (Flight f : flights){
            if (Objects.equals(f.getFrom(), from) && Objects.equals(f.getTo(), to)){
                flag = 1;
                System.out.println(f.getFrom() + "-" + f.getTo() + " " + "DURATION");
            }
        }
        if (flag==0){
            System.out.println("No flights from " + from + " to " + to);
        }
    }
    public void showDirectFlightsTo(String to){
        int flag = 0;
        for (Flight f : flights){
            if (Objects.equals(f.getTo(), to)){
                flag = 1;
                System.out.println(f.getFrom() + "-" + f.getTo() + " " + "DURATION");
            }
        }
    }

}

public class AirportsTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Airports airports = new Airports();
        int n = scanner.nextInt();
        scanner.nextLine();
        String[] codes = new String[n];
        for (int i = 0; i < n; ++i) {
            String al = scanner.nextLine();
            String[] parts = al.split(";");
            airports.addAirport(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]));
            codes[i] = parts[2];
        }
        int nn = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < nn; ++i) {
            String fl = scanner.nextLine();
            String[] parts = fl.split(";");
            airports.addFlights(parts[0], parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
        }
        int f = scanner.nextInt();
        int t = scanner.nextInt();
        String from = codes[f];
        String to = codes[t];
        System.out.printf("===== FLIGHTS FROM %S =====\n", from);
        airports.showFlightsFromAirport(from);
        System.out.printf("===== DIRECT FLIGHTS FROM %S TO %S =====\n", from, to);
        airports.showDirectFlightsFromTo(from, to);
        t += 5;
        t = t % n;
        to = codes[t];
        System.out.printf("===== DIRECT FLIGHTS TO %S =====\n", to);
        airports.showDirectFlightsTo(to);
    }
}

// vashiot kod ovde

