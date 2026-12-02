import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadingExeService {
    static void main(String[] args) {
        ExecutorService exe = Executors.newFixedThreadPool(3);

        exe.submit(() -> System.out.println("Task 1 completed"));
        exe.submit(() -> System.out.println("Task 2 completed"));
        exe.submit(() -> System.out.println("Task 3 completed"));

        exe.shutdown();
    }
}
