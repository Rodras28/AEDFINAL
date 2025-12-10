/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public class Lodging extends Service {
    private int monthlyCost;
    private int freeRooms;

    protected Lodging(String name, Location location, int monthlyCost, int freeRooms) {
        super(name, location);
        this.monthlyCost = monthlyCost;
        this.freeRooms = freeRooms;
    }

    protected static void checkRequirements(int monthlyCost, int freeRooms) {
        if (monthlyCost <= 0) {
            throw new IllegalArgumentException("Invalid room price!");
        }

        if (freeRooms <= 0) {
            throw new IllegalArgumentException("Invalid capacity!");
        }
    }

    public void occupyRoom() {
        if (this.freeRooms <= 0) {
            throw new IllegalStateException("No free rooms available!");
        }

        this.freeRooms--;
    }

    public void vacateRoom() {
        this.freeRooms++;
    }

    protected int getMonthlyCost() {
        return this.monthlyCost;
    }

    protected int getFreeRooms() {
        return this.freeRooms;
    }
}
