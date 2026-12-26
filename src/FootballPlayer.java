public class FootballPlayer {

    private static int nextId = 1;

    private final int id;
    private final String name;
    private int number;
    private double cost;
    private boolean retired;

    public FootballPlayer(String name, int number, double cost) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
        setNumber(number);
        setCost(cost);
        this.retired = false;
        this.id = nextId++;
    }

    public FootballPlayer(String name, int number) {
        this(name, number, 0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public double getCost() {
        return cost;
    }

    public boolean isRetired() {
        return retired;
    }

    public void setNumber(int number) {
        if (number < 1 || number > 99) {
            throw new IllegalArgumentException("Number must be from 1 to 99");
        }
        this.number = number;
    }

    public void setCost(double cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Cost cannot be negative");
        }
        this.cost = cost;
    }

    public void retire() {
        retired = true;
    }

    public void increaseCost(double percent) {
        if (percent < 0) {
            throw new IllegalArgumentException("Percent cannot be negative");
        }
        cost = cost + cost * percent / 100;
    }

    public boolean isExpensive(double limit) {
        return cost > limit;
    }

    @Override
    public String toString() {
        return "FootballPlayer{id=" + id + ", name='" + name + "', number=" + number
                + ", cost=" + cost + ", retired=" + retired + "}";
    }
}