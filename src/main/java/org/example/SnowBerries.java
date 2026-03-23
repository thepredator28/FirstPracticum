package org.example;

public class SnowBerries extends DishDecorator{
        public SnowBerries(IDish dish) { super(dish); }

        @Override
        public String getDescription() {
            return super.getDescription() + " + Снежные ягоды";
        }

        @Override
        public int getCost() {
            return super.getCost() + 5;
        }
}
