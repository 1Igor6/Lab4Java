public class Philosopher extends Thread {
    private final Table table;
    private final int leftFork, rightFork;
    private final int id;

    public Philosopher(int id, Table table) {
        this.id = id;
        this.table = table;

        this.rightFork = id;
        this.leftFork = (id + 1) % 5;
        start();
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Philosopher " + id + " is thinking " + (i + 1) + " times");

            //Змінюємо порядок взяття виделок для останнього філософа
            if (this.id == 4) {
                table.getFork(leftFork);   // Спочатку ліва
                table.getFork(rightFork);  // Потім права
            } else {
                table.getFork(rightFork);  // Спочатку права
                table.getFork(leftFork);   // Потім ліва
            }

            System.out.println("Philosopher " + id + " is eating " + (i + 1) + " times");

            table.putFork(leftFork);
            table.putFork(rightFork);
        }
    }
}