public class FootballPlayerTest {
    public static void main(String[] args) {
        FootballPlayer p = new FootballPlayer("Adilet", 10, 1000);
        check("cost is saved", p.getCost() == 1000);
        p.increaseCost(50);
        check("cost increases by 50%", p.getCost() == 1500);

        check("number 1 is accepted", new FootballPlayer("A", 1).getNumber() == 1);
        check("number 99 is accepted", new FootballPlayer("B", 99).getNumber() == 99);
        check("cost 0 is accepted", new FootballPlayer("C", 5, 0).getCost() == 0);

        Team team = new Team(1);
        check("empty team average is 0", team.averageCost() == 0);
        check("add to team", team.add(p));
        check("full team rejects player", !team.add(p));

        try {
            new FootballPlayer("D", 0);
            check("number 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("number 0 is rejected", true);
        }

        try {
            p.setCost(-1);
            check("negative cost is rejected", false);
        } catch (IllegalArgumentException e) {
            check("negative cost is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}