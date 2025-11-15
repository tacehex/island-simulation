package island;

import entity.animals.herbivores.Duck;
import entity.animals.herbivores.Mouse;
import entity.animals.herbivores.Rabbit;
import entity.animals.predators.Eagle;
import entity.animals.predators.Fox;
import entity.animals.predators.Wolf;
import entity.plants.Plant;

import java.util.HashMap;
import java.util.Map;

public class Island {
    private final int width;
    private final int height;
    private final Location[][] locations;

    public Island(int width, int height) {
        this.width = width;
        this.height = height;
        this.locations = new Location[width][height];
        initializeLocations();
    }

    private void initializeLocations() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                locations[x][y] = new Location(x, y);
            }
        }
    }

    // ОБНОВЛЕННЫЙ МЕТОД инициализации
    public void initialize() {
        System.out.println("🌱 Заселяем остров...");

        // Добавляем растения в каждую клетку
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                // Добавляем 2-3 растения в каждую клетку
                locations[x][y].addPlant(new Plant());
                locations[x][y].addPlant(new Plant());
            }
        }
        System.out.println("✅ Растения добавлены во все клетки");

        // Добавляем животных в разные клетки для разнообразия
        Location center = getLocation(width / 2, height / 2);
        if (center != null) {
            center.addAnimal(new Wolf());
            center.addAnimal(new Rabbit());
            center.addAnimal(new Rabbit());
            center.addAnimal(new Mouse());
            System.out.println("✅ Животные добавлены в центральную клетку");
        }

        // Добавляем в другие клетки
        Location right = getLocation(width / 2 + 1, height / 2);
        if (right != null) {
            right.addAnimal(new Fox());
            right.addAnimal(new Eagle());
            right.addAnimal(new Duck());
            System.out.println("✅ Животные добавлены в правую клетку");
        }
    }

    // ОБНОВЛЕННЫЙ МЕТОД статистики
    public void printStatistics() {
        int totalAnimals = 0;
        int totalPlants = 0;
        Map<String, Integer> animalCounts = new HashMap<>();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                var animals = locations[x][y].getAnimals();
                totalAnimals += animals.size();
                totalPlants += locations[x][y].getPlants().size();

                // Считаем по видам
                for (var animal : animals) {
                    String animalType = animal.getClass().getSimpleName();
                    animalCounts.put(animalType, animalCounts.getOrDefault(animalType, 0) + 1);
                }
            }
        }

        System.out.println("\n=== 📊 СТАТИСТИКА ОСТРОВА ===");
        System.out.println("📏 Размер: " + width + "x" + height);

        // Выводим количество по каждому виду
        for (var entry : animalCounts.entrySet()) {
            System.out.println(getAnimalEmoji(entry.getKey()) + " " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("🌿 Растений: " + totalPlants);
        System.out.println("🐾 Всего животных: " + totalAnimals);
        System.out.println("============================\n");
    }

    // Вспомогательный метод для эмодзи
    private String getAnimalEmoji(String animalType) {
        switch (animalType) {
            case "Wolf":
                return "🐺";
            case "Fox":
                return "🦊";
            case "Eagle":
                return "🦅";
            case "Rabbit":
                return "🐇";
            case "Mouse":
                return "🐁";
            case "Duck":
                return "🦆";
            default:
                return "🐾";
        }
    }

    public void runLifeCycle() {
        System.out.println("\n🔄 ЗАПУСК ЦИКЛА ЖИЗНИ");

        // Собираем всех животных со всего острова
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                var animals = locations[x][y].getAnimals();
                for (var animal : animals) {
                    if (animal.isAlive()) {
                        animal.eat();
                        animal.move();
                        animal.reproduce();
                    }
                }
            }
        }
    }

    public Location getLocation(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return locations[x][y];
        }
        return null;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}