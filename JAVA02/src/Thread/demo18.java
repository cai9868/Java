package Thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


public class demo18 {

    private static int sumEvenIndex = 0;
    private static int sumOddIndex = 0;

    public static void main(String[] args) {
        int arrayLength = 1000000;
        int[] numbers = new int[arrayLength];
        // 生成随机数
        for (int i = 0; i < arrayLength; i++) {
            numbers[i] = (int)(Math.random() * 100) + 1;
        }
        // 计算偶数下标和
        Runnable computeEven = () -> {
            for (int i = 0; i < arrayLength; i += 2) {
                sumEvenIndex += numbers[i];
            }
        };
        // 计算奇数下标和
        Runnable computeOdd = () -> {
            for (int i = 1; i < arrayLength; i += 2) {
                sumOddIndex += numbers[i];
            }
        };
        // 使用 ExecutorService 启动
        ExecutorService service = Executors.newSingleThreadExecutor();
        try {
            service.execute(computeEven);
            service.execute(computeOdd);
            service.awaitTermination(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // 输出总和
        System.out.println("总和 : " + (sumEvenIndex + sumOddIndex));
    }
}
