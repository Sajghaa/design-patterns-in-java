public class WithPrototype {

    public static void main(String[] args) {
        Invoice template = new Invoice("ACME Corp", 100, "Monthly");

        Invoice a = template.copy();
        Invoice b = template.copy();
        Invoice c = template.copy();

        
        a.amount = 999;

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

    public Invoice copy() {
        return new Invoice(this.client, this.amount, this.type);
    }

    void print() {
        System.out.println(type + " invoice for " + client + " = " + amount);
    }
}