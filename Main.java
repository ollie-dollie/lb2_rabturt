public class Main {
    public static void main(String[] args) throws InterruptedException {
        AnimalThread rabbit = new AnimalThread("Кролик", 10);
        AnimalThread turtle = new AnimalThread("Черепаха", 1);

        rabbit.start();
        turtle.start();

        // изменение приоритетов во время забега
        for (int i = 0; i < 15; i++) {
            Thread.sleep(200);

            if (rabbit.getDistance() > turtle.getDistance()) {
                rabbit.setPriority(1);
                turtle.setPriority(10);
            } else {
                turtle.setPriority(1);
                rabbit.setPriority(10);
            }
        }

        rabbit.stopRace();
        turtle.stopRace();

        rabbit.join();
        turtle.join();

        // определение победителя
        System.out.println("\nРезультаты забега:");
        System.out.println("Кролик: " + rabbit.getDistance() + " м");
        System.out.println("Черепаха: " + turtle.getDistance() + " м");

        if (rabbit.getDistance() > turtle.getDistance()) {
            System.out.println("Победил кролик!");
        } else if (turtle.getDistance() > rabbit.getDistance()) {
            System.out.println("Победила черепаха!");
        } else {
            System.out.println("Ничья!");
        }
    }
}

class AnimalThread extends Thread {
    private final String animalName;
    private volatile int distance = 0;
    private volatile boolean running = true;

    AnimalThread(String name, int priority) {
        super(name);
        animalName = name;
        setPriority(priority);
    }

    int getDistance() {
        return distance;
    }

    void stopRace() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            distance += getPriority();

            System.out.println(animalName + ": " + distance + " м");

            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}