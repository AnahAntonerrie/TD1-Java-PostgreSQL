package org.example;

public class Main {
    public static void main(String[] args) {
            DataRetriever dr = new DataRetriever();
        dr.getAllCategory().reversed().forEach( category -> {
            System.out.println("id: " + category.getId() + ", name: " + category.getName());

        });
             System.out.println("-------------------------------");
             System.out.println("Tous les produits page 1, 5 par page");
             dr.getAllProduct.forEach(System.out::println);
}
}