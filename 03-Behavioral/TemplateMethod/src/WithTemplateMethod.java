public class WithTemplateMethod {

    public static void main(String[] args) {
        new Coffee().prepare();
        System.out.println("---");
        new Tea().prepare();
    }
}

abstract class Beverage {

    final void prepare() {
        boilWater();
        brew();         
        pourInCup();
        addCondiments(); 
    }

    void boilWater() {
        System.out.println("Boil water");
    }

    void pourInCup() {
        System.out.println("Pour into cup");
    }

    abstract void brew();
    abstract void addCondiments();
}

class Coffee extends Beverage {
    @Override
    void brew() {
        System.out.println("Brew coffee in filter");
    }

    @Override
    void addCondiments() {
        System.out.println("Add sugar and milk");
    }
}

class Tea extends Beverage {
    @Override
    void brew() {
        System.out.println("Steep tea bag");
    }

    @Override
    void addCondiments() {
        System.out.println("Add lemon");
    }
}