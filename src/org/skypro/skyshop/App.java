package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.searchable.BestResultNotFound;
import org.skypro.skyshop.searchable.SearchEngine;
import org.skypro.skyshop.searchable.Searchable;

import java.util.List;


public class App {
    public static void main(String[] args) throws BestResultNotFound {
        ProductBasket productbasket = new ProductBasket();
        SearchEngine engine = new SearchEngine(5);

        Product product1 = new SimpleProduct("Яблоко ", 50);
        Product product2 = new SimpleProduct("персик", 80);
        FixPriceProduct product3 = new FixPriceProduct("помидор");
        Product product4 = new SimpleProduct("авокадо", 95);
        DiscountedProduct product5 = new DiscountedProduct("dicounted лук", 10, 10);
        Product product6 = new SimpleProduct("виноград", 60);
        engine.add(new Article("как выбрать Овощи", "Смотри витрину"));
        engine.add(new Article("как выбрать арбуз", "Смотри витрину"));
        engine.add(new SimpleProduct("яблоко", 50));
        engine.add(new SimpleProduct("персик", 55));
        engine.add(new SimpleProduct("арбуз", 60));
        engine.add(new SimpleProduct("дыня", 58));
        engine.add(new SimpleProduct("авокадо", 59));

        productbasket.addProduct(product1);
        productbasket.addProduct(product2);
        productbasket.addProduct(product3);
       productbasket.addProduct(product4);
        productbasket.addProduct(product5);

        productbasket.addProduct(product6);

        productbasket.printBasket();
        System.out.println(product5.getName() + " скидка " + product5.discount + " %");
        System.out.println(product3.getName() + " фиксированная цена " + product3.getPrice());
        System.out.println("есть ли молоко" + productbasket.presentsProduct("молоко"));
        productbasket.clean();
        productbasket.printBasket();
        System.out.println("Поиск 'персик'");
       List<Searchable>  results = engine.search("персик");
        for (Searchable item : results) {
            if (item != null) {
                System.out.println(item.getStringRepresentation());

            }
        }

        System.out.println("Поиск 'арбуз'");
        List<Searchable> results1 = engine.search("арбуз");

        for (Searchable item : results1) {
            if (item != null) {
                System.out.println(item.getStringRepresentation());

            }
        }
        try {
            Product incorrect1 = new SimpleProduct(" ", 50);

        } catch (IllegalAccessError | Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            Product incorrect2 = new SimpleProduct("персик ", 0);

        } catch (IllegalAccessError | Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            DiscountedProduct incorrect3 = new DiscountedProduct("dicounted лук", 0, 10);

        } catch (IllegalAccessError | Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            DiscountedProduct incorrect3 = new DiscountedProduct("dicounted лук", 10, 120);

        } catch (IllegalAccessError | Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Поиск лучшего совпадения");
        try{
        Searchable mostly = engine.findMostlyMatch("пер");
            System.out.println("Найдено " + mostly.getStringRepresentation());
        }catch (BestResultNotFound e){
            System.out.println("Ничего не найдено");
        System.out.println(e.getMessage());


            System.out.println(results.size());

        }
        System.out.println("Удаленные продукты");
        List<Product>removed1 = productbasket.removeProductsByName("Яблоко ");

        for (Product  p : removed1) {
            System.out.println( p.getName());

        }
        List<Product>removed2 = productbasket.removeProductsByName("виноград");
        for (Product p : removed2) {
            System.out.println(p.getName());
        }
        System.out.println("Товаров в корзине");
        productbasket.printBasket();
        System.out.println(" ");
        System.out.println("Удаление не существующего продукта");
        List<Product>removed3 = productbasket.removeProductsByName("соя");
        if (removed3.isEmpty()){
            System.out.println("Список пуст");
        }
        productbasket.printBasket();
    }
}







