public class Main {
    public static void main(String[] args) {
        Food food = new Food("Pizza", 50.0, 300);
        Toy toy = new Toy("Lego", 100.0, 7);
        Book book = new Book("Java Programming", 150.0, "John Doe");

        System.out.println("--- Food ---");
        food.display();
        System.out.println();

        System.out.println("--- Toy ---");
        toy.display();
        System.out.println();

        System.out.println("--- Book ---");
        book.display();
    }
}
