public class Main {
    public static void main(String[] args) {
        Runnable task = () -> {
            ConfigurationManager config = ConfigurationManager.getInstance();
            config.setSetting("thread", Thread.currentThread().getName());
            System.out.println("Поток: " + Thread.currentThread().getName() +
                    " использует экземпляр: " + config.hashCode());
        };

        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        try {
            ConfigurationManager config = ConfigurationManager.getInstance();
            config.setSetting("appName", "MyApp");
            config.saveToFile("config.txt");

            config.loadFromFile("config.txt");
            System.out.println("Загруженное значение appName: " + config.getSetting("appName"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
