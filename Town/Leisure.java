/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public class Leisure extends Service {
    private int ticketPrice;
    private int studentDiscount;

    protected Leisure(String name, Location location, int ticketPrice, int studentDiscount) {
        super(name, location);
        this.ticketPrice = ticketPrice;
        this.studentDiscount = studentDiscount;
    }

    protected static void checkRequirements(int ticketPrice, int studentDiscount) {
        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Invalid ticket price!");
        }

        if (studentDiscount < 0 || studentDiscount > 100) {
            throw new IllegalArgumentException("Invalid discount price!");
        }
    }

    public int getTicketPrice() {
        return this.ticketPrice;
    }

    public int getStudentDiscount() {
        return this.studentDiscount;
    }

    public int getFinalPriceForStudent() {
        return this.ticketPrice * (1 - (this.studentDiscount / 100));
    }
}
