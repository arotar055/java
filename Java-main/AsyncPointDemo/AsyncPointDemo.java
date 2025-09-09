import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

// Класс точки
class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    String getQuadrant() {
        if (x > 0 && y > 0) return "I квадрант";
        if (x < 0 && y > 0) return "II квадрант";
        if (x < 0 && y < 0) return "III квадрант";
        if (x > 0 && y < 0) return "IV квадрант";
        if (x == 0 && y == 0) return "в начале координат";
        if (x == 0) return "на оси Y";
        return "на оси X";
    }
}

public class AsyncPointDemo {

    private static final Random rand = new Random();

    private static void randomDelay() {
        try {
            int delay = 100 + rand.nextInt(401); // 100–500 мс
            TimeUnit.MILLISECONDS.sleep(delay);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        CompletableFuture<int[]> future = CompletableFuture
                .supplyAsync(() -> {
                    randomDelay();
                    int[] arr = {rand.nextInt(21) - 10, rand.nextInt(21) - 10};
                    return arr;
                })
                .thenApply(arr -> {
                    randomDelay();
                    return new Point(arr[0], arr[1]);
                })
                .thenApply(point -> {
                    randomDelay();
                    return "Точка (" + point.x + ", " + point.y + ") находится: " + point.getQuadrant();
                })
                .thenApply(message -> {
                    randomDelay();
                    System.out.println(message);
                    return null;
                });

        future.join();
    }
}
