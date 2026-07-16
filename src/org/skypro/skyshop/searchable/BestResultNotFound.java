package org.skypro.skyshop.searchable;

public class BestResultNotFound extends Exception {
    public BestResultNotFound(String search) {
        if (search==null){

            throw new IllegalArgumentException("Имя не может быть пустым");
        }
    }
}
