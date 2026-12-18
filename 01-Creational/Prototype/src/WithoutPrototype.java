public class WithoutPrototype {

    public static void main(String[] args) {
        
        Invoice a = new Invoice("ACME Corp", 100, "Monthly");
        Invoice b = new Invoice("ACME Corp", 100, "Monthly");
        Invoice c = new Invoice("ACME Corp", 100, "Monthly");

        a.print();
        b.print();
        c.print();
    }
}

class Invoice {
    String client;
    int amount;
    String type;

    Invoice(String client, int amount, String type) {
        this.client = client;
        this.amount = amount;
        this.type = type;
    }

    void print() {
        System.out.println(type + " invoice for " + client + " = " + amount);
    }
}