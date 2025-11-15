import island.Island;
import island.Location;

public class Main {
    public static void main(String[] args) {
        Island island = new Island(10, 5);
        System.out.println("✅ Остров создан: " + island.getWidth() + "x" + island.getHeight());

        Location testLocation = island.getLocation(3, 2);
        if (testLocation != null) {
            System.out.println("✅ Локация создана: (" + testLocation.getX() + "," + testLocation.getY() + ")");
        }

        System.out.println("Базовая структура completed.");
    }
}
