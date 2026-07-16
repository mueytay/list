package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {
    public double basePrice;
    public int discount;

    public DiscountedProduct(String name) {
        super(name);
    }

    public DiscountedProduct(String name, double basePrice, int discount) {
        super(name);
        if (basePrice <= 0) {

            throw new IllegalArgumentException(" Базовая цена должна быть строго больше 0");
        }
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException(" Дискаунт может бть в пределах от 0 до 100 %");
        }
        this.basePrice = basePrice;
        this.discount = discount;

    }

    @Override
    public boolean isSpecial() {
        return true;

    }

    @Override
    public int getPrice() {
        return (int) (basePrice - (basePrice * discount / 100.0));

    }


}


