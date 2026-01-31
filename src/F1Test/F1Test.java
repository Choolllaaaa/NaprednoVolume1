package F1Test;

import java.io.*;
import java.sql.Driver;
import java.util.*;

class F1Driver {
    private String driver_name;
    private String lap1;
    private String lap2;
    private String lap3;
    private Map<String, Integer> fastest_laptime_map;
    private String fastest_lap;

    public F1Driver(String driver_name, String lap1, String lap2, String lap3) {
        this.driver_name = driver_name;
        this.lap1 = lap1;
        this.lap2 = lap2;
        this.lap3 = lap3;
        fastest_laptime_map = new HashMap<>();
    }

    public void findBestLapTime() {
        String[] lap1 = this.lap1.split(":");
        String[] lap2 = this.lap2.split(":");
        String[] lap3 = this.lap3.split(":");

        int l1 = Integer.parseInt(lap1[0]) * 60000 + Integer.parseInt(lap1[1]) * 1000 + Integer.parseInt(lap1[2]);
        int l2 = Integer.parseInt(lap2[0]) * 60000 + Integer.parseInt(lap2[1]) * 1000 + Integer.parseInt(lap2[2]);
        int l3 = Integer.parseInt(lap3[0]) * 60000 + Integer.parseInt(lap3[1]) * 1000 + Integer.parseInt(lap3[2]);

        ArrayList<Integer> laptimes = new ArrayList<>();
        laptimes.add(l1);
        laptimes.add(l2);
        laptimes.add(l3);

        Collections.sort(laptimes);

        if (laptimes.get(0) == l1) {
            fastest_laptime_map.put(this.driver_name, l1);
            fastest_lap = this.lap1;
        }
        if (laptimes.get(0) == l2) {
            fastest_laptime_map.put(this.driver_name, l2);
            fastest_lap = this.lap2;
        }
        if (laptimes.get(0) == l3) {
            fastest_laptime_map.put(this.driver_name, l3);
            fastest_lap = this.lap3;
        }

    }

    public String getDriver_name() {return driver_name;}
    public String getLap1() {return lap1;}
    public String getLap2() {return lap2;}
    public String getLap3() {return lap3;}
    public Map<String, Integer> getFastest_laptime_map() {return fastest_laptime_map;}
    public String getFastest_lap() {return fastest_lap;}

}

class compareDrivers implements Comparator<F1Driver>{
    @Override
    public int compare(F1Driver driver1, F1Driver driver2) {
        driver1.findBestLapTime();
        driver2.findBestLapTime();
       return Integer.compare(driver1.getFastest_laptime_map().get(driver1.getDriver_name()), driver2.getFastest_laptime_map().get(driver2.getDriver_name()));
    }
}

    class F1Race {

    List<F1Driver> lista;

    public F1Race(){
        lista = new ArrayList<>();
    }

    void readResults(InputStream inputStream) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String line = reader.readLine();
        while(line!=null && !line.isEmpty()){

            String[] splitted_line = line.split("\\s+");

            String name = splitted_line[0];
            String lap1 = splitted_line[1];
            String lap2 = splitted_line[2];
            String lap3 = splitted_line[3];

            F1Driver driver = new F1Driver(name, lap1, lap2, lap3);
            lista.add(driver);

            line = reader.readLine();
        }
    }


    void printSorted(OutputStream outputStream){

        PrintWriter writer = new PrintWriter(new OutputStreamWriter(outputStream));
        lista.sort(new compareDrivers());
        int i = 1;

        for (F1Driver driver : lista){
                writer.printf("%d. %-9s %10s%n", i, driver.getDriver_name(), driver.getFastest_lap());
                writer.flush();
                i++;
        }
    }
}
public class F1Test {

    public static void main(String[] args) throws IOException {
        F1Race f1Race = new F1Race();
        f1Race.readResults(System.in);
        f1Race.printSorted(System.out);
    }

}
