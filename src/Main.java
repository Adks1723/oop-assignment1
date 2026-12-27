public class Main {
    public static void main(String[] args) {
        Team team = new Team(2);
        System.out.println("Empty team:");
        team.printAll();

        FootballPlayer first = new FootballPlayer("Adilet", 10, 5000);
        FootballPlayer second = new FootballPlayer("Abylai", 7);

        System.out.println("Added Adilet: " + team.add(first));
        System.out.println("Added Abylai: " + team.add(second));
        System.out.println("Added to full team: " + team.add(new FootballPlayer("Max", 1)));

        second.setCost(3000);
        second.setNumber(9);
        first.increaseCost(10);
        second.retire();

        System.out.println("All players:");
        team.printAll();

        System.out.println("Name: " + first.getName());
        System.out.println("Number: " + first.getNumber());
        System.out.println("Cost: " + first.getCost());
        System.out.println("Retired: " + first.isRetired());
        System.out.println("Costs more than 4000: " + first.isExpensive(4000));

        System.out.println("Found: " + team.findById(first.getId()));
        System.out.println("Average cost: " + team.averageCost());
        System.out.println("Active players: " + team.countActive());
        System.out.println("Removed Alex: " + team.removeById(first.getId()));
        System.out.println("Team size: " + team.getSize());

        try {
            new FootballPlayer("Wrong", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}