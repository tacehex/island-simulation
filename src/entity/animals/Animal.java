// src/entity/animals/Animal.java
package entity.animals;

import island.Location;

public abstract class Animal {
    protected double weight;
    protected int maxPerCell;
    protected int speed;
    protected double foodNeeded;

    protected boolean isAlive = true;
    protected Location currentLocation;

    public abstract boolean eat();
    public abstract void move();
    public abstract void reproduce();

    public void setCurrentLocation(Location location) {
        this.currentLocation = location;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isAlive() {
        return isAlive;
    }

    protected void die() {
        this.isAlive = false;
        if (currentLocation != null) {
            currentLocation.removeAnimal(this);
        }
    }
}