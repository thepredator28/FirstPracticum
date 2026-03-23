package org.example;

public abstract class DishDecorator implements IDish {
    protected IDish decoratedDish;


    public DishDecorator(IDish dish) {
        this.decoratedDish = dish;
    }

    @Override
    public String getDescription() {
        return decoratedDish.getDescription();
    }

    @Override
    public int getCost() {
        return decoratedDish.getCost();
    }
}