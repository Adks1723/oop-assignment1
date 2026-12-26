public class Team {

    private final FootballPlayer[] players;
    private int size;

    public Team(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        players = new FootballPlayer[capacity];
    }

    public boolean add(FootballPlayer player) {
        if (player == null || size == players.length) {
            return false;
        }
        players[size] = player;
        size++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                players[i] = players[size - 1];
                players[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }

    public FootballPlayer findById(int id) {
        for (int i = 0; i < size; i++) {
            if (players[i].getId() == id) {
                return players[i];
            }
        }
        return null;
    }

    public double averageCost() {
        if (size == 0) {
            return 0;
        }
        double sum = 0;
        for (int i = 0; i < size; i++) {
            sum += players[i].getCost();
        }
        return sum / size;
    }

    public int countActive() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            if (!players[i].isRetired()) {
                count++;
            }
        }
        return count;
    }

    public int getSize() {
        return size;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("Team is empty");
        }
        for (int i = 0; i < size; i++) {
            System.out.println(players[i]);
        }
    }
}