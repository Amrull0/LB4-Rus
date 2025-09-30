class EggVoice extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Яйцо");
            try {
                Thread.sleep(100); // задержка для наглядности
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        EggVoice egg = new EggVoice();

        System.out.println("Спор начат");
        egg.start(); // запускаем поток "Яйцо"

        for (int i = 0; i < 5; i++) {
            System.out.println("Курица");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        try {
            egg.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Спор закончен!");
        // определяем, кто сказал последнее слово
        if (egg.isAlive()) {
            System.out.println("Победило яйцо!");
        } else {
            System.out.println("Победила курица!");
        }
    }
}