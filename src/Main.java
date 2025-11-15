import island.Island;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 ЗАПУСК СИМУЛЯЦИИ ОСТРОВА");
        System.out.println("=============================");

        // 1. Создаем остров 5x5 клеток (маленький для теста)
        Island island = new Island(5, 5);
        System.out.println("✅ Остров создан: " + island.getWidth() + "x" + island.getHeight());

        // 2. Заселяем остров
        island.initialize();

        // 3. Показываем начальную статистику
        island.printStatistics();

        // 4. Запускаем несколько циклов жизни
        for (int day = 1; day <= 3; day++) {
            System.out.println("📅 ДЕНЬ " + day);
            island.runLifeCycle();
            island.printStatistics();

            // Пауза между днями
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("🎉 Симуляция завершена!");
    }
}