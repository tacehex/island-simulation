// src/config/SimulationSettings.java
package config;

import java.util.HashMap;
import java.util.Map;

/**
 * КЛАСС ДЛЯ ХРАНЕНИЯ ВСЕХ НАСТРОЕК СИМУЛЯЦИИ
 */
public class SimulationSettings {

    public static final int ISLAND_WIDTH = 10;
    public static final int ISLAND_HEIGHT = 5;

    // Вероятности поедания (пока что упрощенка, лень...)
    public static final Map<String, Map<String, Integer>> EAT_PROBABILITY = new HashMap<>();

    static {
        initializeEatProbability();
    }

    private static void initializeEatProbability() {
        // Волк
        Map<String, Integer> wolfDiet = new HashMap<>();
        wolfDiet.put("Rabbit", 60);
        wolfDiet.put("Mouse", 80);
        EAT_PROBABILITY.put("Wolf", wolfDiet);

        // Лиса
        Map<String, Integer> foxDiet = new HashMap<>();
        foxDiet.put("Rabbit", 70);
        foxDiet.put("Mouse", 90);
        foxDiet.put("Duck", 60);
        EAT_PROBABILITY.put("Fox", foxDiet);

        // Орел
        Map<String, Integer> eagleDiet = new HashMap<>();
        eagleDiet.put("Rabbit", 90);
        eagleDiet.put("Mouse", 90);
        eagleDiet.put("Fox", 10);
        eagleDiet.put("Duck", 80);
        EAT_PROBABILITY.put("Eagle", eagleDiet);

        // Мышь (ест гусениц)
        Map<String, Integer> mouseDiet = new HashMap<>();
        mouseDiet.put("Caterpillar", 90);
        EAT_PROBABILITY.put("Mouse", mouseDiet);

        // Утка (ест гусениц)
        Map<String, Integer> duckDiet = new HashMap<>();
        duckDiet.put("Caterpillar", 90);
        EAT_PROBABILITY.put("Duck", duckDiet);
    }

    // Метод для получения вероятности поедания
    public static int getEatProbability(String predator, String prey) {
        Map<String, Integer> diet = EAT_PROBABILITY.get(predator);
        if (diet != null && diet.containsKey(prey)) {
            return diet.get(prey);
        }
        return 0; // Если не может съесть - вероятность 0%
    }
}