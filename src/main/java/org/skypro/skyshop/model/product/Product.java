package org.skypro.skyshop.model.product;
import java.util.UUID;

import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;

public abstract class Product implements Searchable {
    private final String name;
        private final UUID id;

    public Product(String name, UUID id){
        this.id = id;
        if(name==null || name.isBlank()){
            throw new IllegalArgumentException("Название продукта не может быть пустым " +
                    "или состоять только из пробелов");
        }
        this.name = name;
    }
    @Override
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();
    @Override
    public String searchText(){
        return getName();
    }
    @Override
    public String searchContent(){
        return "PRODUCT";
    }
    @Override
    public  String searchName(){
        return getName();
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj)return true;
        if(obj==null || getClass()!=obj.getClass()) return false;
        Product product = (Product) obj;
        return Objects.equals(name,product.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(name);

    }
}