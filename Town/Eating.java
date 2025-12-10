/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public class Eating extends Service {
    private int dailyMenuCost;
    private int numberOfSeats;
    
    protected Eating(String name, Location location, int dailyMenuCost, int numberOfSeats) {
        super(name, location);
        this.dailyMenuCost = dailyMenuCost;
        this.numberOfSeats = numberOfSeats;
    }

    protected static void checkRequirements(int dailyMenuCost, int numberOfSeats) {
        if (dailyMenuCost <= 0) {
            throw new IllegalArgumentException("Invalid menu price!");
        }

        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException("Invalid capacity!");
        }
    }

    public int getMenuCost() {
        return this.dailyMenuCost;
    }

    public int getNumberOfSeats() {
        return this.numberOfSeats;
    }

    protected void occupySeat() {
        this.numberOfSeats--;
    }

    protected void vacateSeat() {
        this.numberOfSeats++;
    }
}
