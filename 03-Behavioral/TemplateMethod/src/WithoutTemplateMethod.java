public class WithoutTemplateMethod {

    public static void main(String[] args) {
        new Coffee().make();
        System.out.println("---");
        new Tea().make();
    }
}

class Coffee {
    void make() {
        System.out.println("Boil water");
        System.out.println("Brew coffee in filter");
        System.out.println("Pour into cup");
        System.out.println("Add sugar and milk");
    }
}

class Tea {
    void make() {
        System.out.println("Boil water");
        System.out.println("Steep tea bag");
        System.out.println("Pour into cup");
        System.out.println("Add lemon");
    }
}