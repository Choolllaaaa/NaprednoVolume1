//package HealthyMeals;
//import java.io.*;
//import java.util.*;
//import java.util.stream.Collectors;
//
//class Person{
//    private int person_id;
//    private int num_healthy_meals = 0;
//    List<String> meals;
//    public Person(int person_id, List<String> meals){
//        this.person_id = person_id;
//        this.num_healthy_meals = 0;
//        this.meals = meals;
//    }
//
//    public int getPerson_id() {return person_id;}
//    public int getNum_healthy_meals() {return num_healthy_meals;}
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("Person ID: " + this.person_id + "(healthy meals: " + this.num_healthy_meals + ")\n");
//        return sb.toString();
//    }
//
//    public static Object CreatePerson(String s) {
//        String[] tokens = s.split("\\s+");
//        int id = Integer.parseInt(tokens[0]);
//        List<String> meals = new ArrayList<>();
//
//        for (int i = 1; i < tokens.length; i++) {
//            meals.add(tokens[i]);
//        }
//        return new Person(id, meals);
//    }
//}
//
//
//public class HealthyMeals{
//
//    List<String> healthymeals;
//
//    public HealthyMeals(){
//        healthymeals = new ArrayList<>();
//    }
//
//    public void evaluate(InputStream is, OutputStream os) {
//        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
//        PrintWriter pw = new PrintWriter(new OutputStreamWriter(os));
//
//        try {
//            healthymeals = Arrays.stream(reader.readLine().split("\\s+")).toList();
//            reader.lines()
//                    .filter(Objects::nonNull)
//                    .map(Person :: CreatePerson)
//                    .sorted(Comparator.comparing((Person p) -> p.countHealthyMeals))
//
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public static void main(String[] args) {
//        HealthyMeals healthyMeals = new HealthyMeals();
//        healthyMeals.evaluate(System.in, System.out);
//    }
//}
//
//
//
//
//
//





//
//
//
//
//
//package HealthyMeals;
//import java.io.*;
//import java.util.*;
//import java.util.stream.Collectors;
//
//class Person{
//    private int person_id;
//    private int num_healthy_meals;
//
//    public Person(int person_id, int num_healthy_meals){
//        this.person_id = person_id;
//        this.num_healthy_meals = num_healthy_meals;
//    }
//
//    public int getPerson_id() {return person_id;}
//    public int getNum_healthy_meals() {return num_healthy_meals;}
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        sb.append("Person ID: " + this.person_id + "(healthy meals: " + this.num_healthy_meals + ")\n");
//        return sb.toString();
//    }
//}
//
//class compareByHealthyMealsNumber implements Comparator<Person>{
//    @Override
//    public int compare(Person person1, Person person2) {
//        if (person1.getNum_healthy_meals() != person2.getNum_healthy_meals()){
//            return Integer.compare(person1.getNum_healthy_meals(), person2.getNum_healthy_meals());
//        }
//        else{
//            return Integer.compare(person1.getPerson_id(), person2.getPerson_id());
//        }
//    }
//}
//
//public class HealthyMeals{
//    List<String> healthymeals;
//    List<Person> persons;
//
//    public HealthyMeals(){
//        healthymeals = new ArrayList<>();
//        persons = new ArrayList<>();
//    }
//
//    public void evaluate(InputStream is, OutputStream os) {
//        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
//        PrintWriter pw = new PrintWriter(new OutputStreamWriter(os));
//
//        String line = null;
//        try {
//            line = reader.readLine();
//            String[] first_line = line.split("\\s+");
//            healthymeals.addAll(Arrays.asList(first_line));
//
//            line = reader.readLine();
//            while (line!=null && !line.isEmpty()){
//                String[] splitted_line = line.split("\\s+");
//                int id = Integer.parseInt(splitted_line[0]);
//                int num_healthy_meals = 0;
//                Set<String> meals = new HashSet<>();
//                for (int i = 1; i < splitted_line.length; i++) {
//                    meals.add(splitted_line[i]);
//                }
//                for (int i = 0; i < healthymeals.size(); i++) {
//                    if (meals.contains(healthymeals.get(i))){
//                        num_healthy_meals++;
//                    }
//                }
//                Person person = new Person(id, num_healthy_meals);
//                persons.add(person);
//                line = reader.readLine();
//            }
//
//            persons.sort(new compareByHealthyMealsNumber());
//            for (Person person : persons){
//                pw.write(person.toString());
//
//            }
//            pw.flush();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    public static void main(String[] args) {
//        HealthyMeals healthyMeals = new HealthyMeals();
//        healthyMeals.evaluate(System.in, System.out);
//    }
//}