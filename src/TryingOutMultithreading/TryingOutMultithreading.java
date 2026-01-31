package TryingOutMultithreading;
import java.util.*;
import java.lang.Thread;
import java.util.concurrent.*;

public class TryingOutMultithreading {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("Hello main");

        int n = 40;
        ExecutorService pool = Executors.newFixedThreadPool(n);

        List<Callable<String>> tasks = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            final int id = i;
            tasks.add(() -> "Hello Thread-" + id);
        }

        List<Future<String>> results = pool.invokeAll(tasks);

        for (Future<String> f : results) {
            System.out.println(f.get());
        }

        pool.shutdown();
        System.out.println("Done!");

//        System.out.println("Hello main");
//
//        int n = 50;
//
//        String[] results = new String[n]; //n
//        Thread[] threads = new Thread[n];
//
//        for (int i = 0; i < n; i++) {
//            final int id = i;
//            threads[i] = new Thread(() -> results[id] = "Hello Thread-" + id);//n
//            threads[i].start();
//        }
//
//        for (Thread t : threads) t.join();
//
//        for (int i = 0; i < n; i++) {
//            System.out.println(results[i]);
//        }
//
//        System.out.println("Done!");

    }
}

