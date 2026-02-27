public class Main {

    public static void main(String[] args) {

        //  objetos
        Product p1 = new Product("P01", "Laptop", 2500.0, 10);
        Product p2 = new Product("P02", "Mouse", 50.0, 30);

        // atributos 
        p1.setPrice(2400.0);
        p2.setStock(25);

        // getters
        System.out.println("Nombre producto 1: " + p1.getName());
        System.out.println("Precio producto 1: " + p1.getPrice());

        System.out.println("Nombre producto 2: " + p2.getName());
        System.out.println("Stock producto 2: " + p2.getStock());

        //  toString()
        System.out.println("\nInformación completa:");
        System.out.println(p1);
        System.out.println(p2);
    }
}