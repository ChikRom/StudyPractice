package ru.mirea.practice.participant;

public class ProductManager extends Participant {
    public ProductManager(long id, String fullName) {
        super(id, fullName, "product_manager");
    }
    @Override
    public String getRoleDescription() { return "Менеджер продукта"; }
}