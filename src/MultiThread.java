public class MultiThread {
    public static void main(String[] args) throws InterruptedException {

        final int[] count1 = {0};
        final int[] count2 = {0};

        Thread thread1 = new Thread(() -> {
            for (int i = 1; i <= 1_000_000; i++) {
                if (i % 21 == 0 && String.valueOf(i).contains("3")) {
                    System.out.println(i);
                    count1[0]++;
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 1_000_001; i <= 2_000_000; i++) {
                if (i % 21 == 0 && String.valueOf(i).contains("3")) {
                    System.out.println(i);
                    count2[0]++;
                }
            }
        });

        // Запускаем потоки 1 и 2
        thread1.start();
        thread2.start();

        // Ждём завершения работы потоков
        thread1.join();
        thread2.join();

        int total = count1[0] + count2[0];
        System.out.println("Numbers, which contains 3 and could be divided by 21: " + total);
    }
}
