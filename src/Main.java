public class Main {
    public static void main(String[] args) {

        int count = 0;

        for (int i = 1; i <= 2_000_000; i++) {
            if (i % 21 == 0 && String.valueOf(i).contains("3")) {
                System.out.println(i); //вывод на экран этиъ чисел
                count++;
            }
        }
        System.out.println("Numbers, which contains 3 and could be divided by 21: " + count); //общее количество

    }
}

