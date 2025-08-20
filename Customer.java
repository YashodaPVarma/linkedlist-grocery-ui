public class Customer {
    private final int id;
    private final String name;
    private final int items; // items in cart (proxy for service time)

    public Customer(int id, String name, int items) {
        this.id = id;
        this.name = name;
        this.items = items;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getItems() { return items; }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + items + " items)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        return id == ((Customer) o).id;
    }

    @Override
    public int hashCode() { return Integer.hashCode(id); }
}
