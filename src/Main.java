public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Electronics");
        products[0].setPrice(320000.0);

        products[1] = new Product("Desk", "Furniture", 55000.0);

        products[2] = new Product();
        products[2].setName("Headphones");
        products[2].setCategory("Audio");
        products[2].setPrice(28000.0);

        products[3] = new Product("Water Bottle", "Sports", 4500.0);
        products[4] = new Product("Keyboard", "Computer Accessories", 22000.0);

        System.out.println("      PRODUCT MANAGEMENT SYSTEM      ");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}