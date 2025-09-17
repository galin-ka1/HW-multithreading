import java.util.Scanner;

public class MultiThreadByUser {

    public static void main(String[] args) throws InterruptedException {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of threads: ");
        int numberThreads = input.nextInt();

        final int max = 2_000_000;
        final int[] counts = new int[numberThreads]; // массив для хранения количества чисел от каждого потока
        Thread[] threads = new Thread[numberThreads]; // массив потоков

        int rangePerThread = max / numberThreads;

        for (int t = 0; t < numberThreads; t++) {
            final int threadIndex = t;

            // Вычисляем диапазон для каждого потока
            int start = threadIndex * rangePerThread + 1;
            int end = (threadIndex == numberThreads - 1) ? max : (start + rangePerThread - 1);

            threads[t] = new Thread(() -> {
                for (int i = start; i <= end; i++) {
                    if (i % 21 == 0 && String.valueOf(i).contains("3")) {
                        System.out.println(i);
                        counts[threadIndex]++;
                    }
                }
            });

            threads[t].start(); // запускаем каждый поток массива
        }

        // Ждём завершения всех потоков
        for (int t = 0; t < numberThreads; t++) {
            threads[t].join();
        }

        // Считаем общее количество чисел по условию
        int total = 0;
        for (int count : counts) {
            total += count;
        }

        System.out.println("Total numbers divisible by 21 and containing '3': " + total);
    }
}

