package org.example;

public class DoubleDeerPortion extends DishDecorator {
    public DoubleDeerPortion(IDish dish) { super(dish); }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Двойная порция оленятины";
    }

    @Override
    public int getCost() {
        return super.getCost() + 20;
    }
}