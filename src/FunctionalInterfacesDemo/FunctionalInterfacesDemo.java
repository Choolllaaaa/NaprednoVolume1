package FunctionalInterfacesDemo;
import java.time.Instant;
import java.util.*;
import java.util.function.*;

public class FunctionalInterfacesDemo {
    public static void main(String[] args) {
        Function<String, Integer> stringLength = (str) -> str.length();
        System.out.println("Length of hello is: " + stringLength.apply("hello"));

        BiFunction<Integer, Integer, Integer> bifunction = (a,b) -> a + b;
        System.out.println("Result of 5 + 5 is: " + bifunction.apply(5,5));

        Predicate<Integer> evenOdd = (a) ->  a%2==0;
        System.out.println("This will return true if 68 is an even number: " + evenOdd.test(68));

        Consumer<String> printString = (str) -> System.out.println(str);
        printString.accept("slgknerg");

        Supplier<Long> miliSec = () -> System.currentTimeMillis();
        System.out.println("The time right now is: " + miliSec.get());

        Function<String, Integer> s = new Function<>(){ //isto kako ona pogore samo ne so
            @Override                                   // lambda tuku so anonimna klasa
            public Integer apply(String s) {
                return s.length();
            }
        };
        int a = s.apply("Hello");
        System.out.println(a);
    }
}
