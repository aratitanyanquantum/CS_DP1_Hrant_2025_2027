class Cart {
}

class POSline {
    private String id;
    private boolean active;
    private Cart[] line;
    private int size;

    public POSline(String id, int capacity) {
        this.id = id;
        this.active = true;
        this.line = new Cart[capacity];
        this.size = 0;
    }

    public String getId() {
        return id;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Cart getLine(int n) {
        if (n >= 0 && n < size) {
            return line[n];
        }
        return null;
    }

    // adds a new cart to the end of the line
    public void joinLine(Cart newCart) {
        if (size < line.length) {
            line[size] = newCart;
            size++;
        } else {
            System.out.println("Line is full.");
        }
    }

    // removes the first cart in the line
    public void checkoutCart() {
        if (size > 0) {
            System.out.println(line[0] + " checked out.");

            for (int i = 0; i < size - 1; i++) {
                line[i] = line[i + 1];
            }

            line[size - 1] = null;
            size--;
        } else {
            System.out.println("No carts in line.");
        }
    }

    public Cart leaveLine(int n) {
        if (n >= 0 && n < size) {
            Cart removed = line[n];

            for (int i = n; i < size - 1; i++) {
                line[i] = line[i + 1];
            }

            line[size - 1] = null;
            size--;

            return removed;
        }

        return null;
    }

    public void displayLine() {
        System.out.println("POS Line " + id + ":");

        if (size == 0) {
            System.out.println("Empty line");
        } else {
            for (int i = 0; i < size; i++) {
                System.out.println((i + 1) + ". " + line[i]);
            }
        }

        System.out.println();
    }
}

class POSsystem {
    private POSline[] counters;

    public POSsystem(int numberOfCounters) {
        counters = new POSline[numberOfCounters];
    }

    public void addCounter(int index, POSline line) {
        counters[index] = line;
    }

    public POSline getCounter(int index) {
        return counters[index];
    }
}

public class POSsystemDemo {
    public static void main(String[] args) {

        POSsystem system = new POSsystem(2);

        POSline line1 = new POSline("A", 5);
        POSline line2 = new POSline("B", 5);

        system.addCounter(0, line1);
        system.addCounter(1, line2);

        Cart c1 = new Cart();
        Cart c2 = new Cart();
        Cart c3 = new Cart();

        line1.joinLine(c1);
        line1.joinLine(c2);
        line1.joinLine(c3);

        line1.displayLine();

        line1.checkoutCart();

        line1.displayLine();

        Cart removed = line1.leaveLine(0);
        System.out.println("Removed cart: " + removed);

        line1.displayLine();
    }
}