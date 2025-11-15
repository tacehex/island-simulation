package entity.animals.herbivores;

import entity.plants.Plant;

public class Mouse extends Herbivore {

    public Mouse() {
        this.weight = 0.05;
        this.maxPerCell = 500;
        this.speed = 1;
        this.foodNeeded = 0.01;
    }

    @Override
    public boolean eat() {
        System.out.println("🐁 Мышь ищет еду...");

        // Сначала попробуем найти растения
        var plants = currentLocation.getPlants();
        if (!plants.isEmpty()) {
            Plant plant = plants.get(0);
            currentLocation.removePlant(plant);
            System.out.println("🐁 Мышь съела растение");
            return true;
        }

        // Если растений нет, может съесть гусеницу
        var animals = currentLocation.getAnimals();
        for (var animal : animals) {
            if (animal != this && animal.getClass().getSimpleName().equals("Caterpillar")) {
                currentLocation.removeAnimal(animal);
                System.out.println("🐁 Мышь съела гусеницу");
                return true;
            }
        }

        System.out.println("🐁 Мышь не нашла еды");
        return false;
    }

    @Override
    public void move() {
        System.out.println("🐁 Мышь бежит");
    }

    @Override
    public void reproduce() {
        long mouseCount = currentLocation.getAnimals().stream()
                .filter(animal -> animal instanceof Mouse)
                .count();

        if (mouseCount >= 1) {
            System.out.println("🐁 Родилась новая мышь!");
            currentLocation.addAnimal(new Mouse());
        }
    }

    @Override
    public String toString() {
        return "🐁 Мышь (" + weight + "кг)";
    }
}