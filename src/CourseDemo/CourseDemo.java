package CourseDemo;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


class Student{
    public final String index;
    public String name;
    public int grade;
    public int attendance;

    public Student(String index, String name, int grade, int attendance){
        this.index = index;
        this.name = name;
        if (grade < 5 || grade > 10) {
            throw new IllegalArgumentException("Grade must be between 5 and 10");
        }
        this.grade = grade;
        this.attendance = attendance;
    }

    public int getGrade(){
        return this.grade;
    }

    public int getAttendance(){
        return this.attendance;
    }

    @Override
    public String toString() {
        return "INDEX: " + this.index + " NAME: " + this.name + " GRADE: " + this.grade + " ATTENDANCE" + this.attendance;
    }

//   Namesto method, eve so functional interface setter:

//    Consumer<Integer> changeGrade = (g) -> {
//        if (g>=5 && g<=10){
//            grade = g;
//        }
//        else{
//            System.out.println("ERROR, please enter a valid grade!");
//        }
//    };


    public void gradeSetter(int g){
        if (g<5 || g>10){
            throw new IllegalArgumentException("Grade must be between 5 and 10!");
        }
        else{
            this.grade = g;
        }
    }


}

class Course{

    private final String coursename;
    private final Student[] students;
    private int size = 0;
    private Supplier<Student> supplier;

    public Course(String coursename, int capacity){
        this.coursename = coursename;
        this.students = new Student[capacity];
    }

    public int getSize(){
        return size;
    }

    public int capacity(){
        return students.length;
    }

    public void enroll(Supplier<Student> supplier){
        if (size < capacity()){
            students[size++] = supplier.get();
        }
        else{
            System.out.println("Max capacity reached!");
        }
    }

    public void forEach(Consumer<Student> action){
        for (int i = 0; i < size; i++) {
            action.accept(students[i]);
        }
    }

    public int count(Predicate<Student> condition){
        int n=0;
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])){
                n++;
            }
        }
        return n;
    }

    public Student findFirst(Predicate<Student> condition){
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])){
                return students[i];
            }
        }
        return null;
    }

    public List<Student> filter(Predicate<Student> condition){
        List<Student> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])){
                list.addLast(students[i]);
            }
        }
        if (list.getFirst() != null){
            return list;
        }
        else{
            return null;
        }
    }

    public List<String> mapToLabels(Function<Student, String> mapper){
        List<String> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(mapper.apply(students[i]));
        }
        return list;
    }

    public void mutate(Consumer<Student> mutator){
        for (int i = 0; i < size; i++) {
            mutator.accept(students[i]);
        }
    }

    public void conditionalMutate(Predicate<Student> condition, Consumer<Student> mutator){
        for (int i = 0; i < size; i++) {
            if (condition.test(students[i])){
                mutator.accept(students[i]);
            }
        }
    }

    @Override
    public String toString() {
        return "COURSE NAME: " + coursename + " NUMBER OF STUDENTS: " + size + " " + Arrays.toString(students);
    }
}

public class CourseDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Course course = new Course("Course1", 10);

        int n = sc.nextInt();

        Supplier<Student> s = () -> {
            String line = sc.nextLine();
            String[] sentence = line.split("\\s+");
            return new Student(sentence[0], sentence[1], Integer.parseInt(sentence[3]), Integer.parseInt(sentence[3]));
        };


        for (int i = 0; i < n; i++) {
            course.enroll(s);
        }

        sc.close();

        course.forEach(System.out::println);

        Predicate<Student> isPassing = student -> student.getGrade() >= 6;
        Predicate<Student> goodAttendance = student -> student.getAttendance() >= 70;
        Predicate<Student> passingAndPresent = isPassing.and(goodAttendance);

        System.out.println("\n=== Students with passing grade and good attendance ===");
     //   Student[] passing = course.filter(passingAndPresent);
       // for (Student student : passing) System.out.println(s);

    }
}
        /*
        * (1) Create Scanner sc
        (2) Define Supplier<Student> studentFromInput (captures sc)
        (3) Loop i=0
        enroll() calls studentFromInput.get()
        => asks for "index name grade attendance"
        => reads values, creates Student #1
        (4) Loop i=1
        same Supplier used again
        => reads next Student #2
        (5) Loop i=2
        same Supplier used again
        => reads next Student #3
        (6) Done looping, close Scanner sc
        * */

