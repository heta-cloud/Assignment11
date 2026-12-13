class Product {
String name;
double price;

Product(String name, double price) {
    this.name = name;
    this.price = price;
}
}

public class Question45 {
public static void main(String[] args) {
Product[] products = {
new Product("Laptop", 800),
new Product("Phone", 400),
new Product("Tablet", 300)
};

    for (Product product : products) {
        System.out.println(product.name + " " + product.price);
    }
}
}
