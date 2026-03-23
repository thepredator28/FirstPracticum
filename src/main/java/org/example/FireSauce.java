package org.example;

public class FireSauce extends DishDecorator {
    public FireSauce(IDish dish) { super(dish); }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Огненный соус";
    }

    @Override
    public int getCost() {
        return super.getCost() + 10;
    }
}
