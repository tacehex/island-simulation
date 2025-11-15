import config.SimulationSettings;
import island.Island;
import service.SimulationManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 ЗАПУСК МНОГОПОТОЧНОЙ СИМУЛЯЦИИ ОСТРОВА");
        System.out.println("===========================================");

        // Создаем остров
        Island island = new Island(SimulationSettings.ISLAND_WIDTH, SimulationSettings.ISLAND_HEIGHT);

        // Создаем менеджер симуляции
        SimulationManager simulationManager = new SimulationManager(island);

        // Запускаем симуляцию
        simulationManager.startSimulation();

        // Добавляем управление с клавиатуры
        addShutdownHook(simulationManager);
        waitForUserStop(simulationManager);
    }

    private static void addShutdownHook(SimulationManager simulationManager) {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\n🔚 Завершение работы...");
            simulationManager.stopSimulation();
        }));
    }

    private static void waitForUserStop(SimulationManager simulationManager) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n⏎ Нажмите Enter для остановки симуляции...");

        scanner.nextLine(); // Ждем нажатия Enter
        scanner.close();

        simulationManager.stopSimulation();
        System.out.println("🎉 Симуляция завершена!");
    }
}