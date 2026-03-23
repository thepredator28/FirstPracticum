package org.example;

public class NordicBread extends DishDecorator {
    public NordicBread(IDish dish) { super(dish); }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Нордская лепешка";
    }

    @Override
    public int getCost() {
        return super.getCost() + 7;
    }

}
