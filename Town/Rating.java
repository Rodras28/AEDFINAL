/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public enum Rating {
    OneStar(1),
    TwoStars(2),
    ThreeStars(3),
    FourStars(4),
    FiveStars(5);

    private int stars;

    private Rating(int stars) {
        this.stars = stars;
    }

    public int getStars() {
        return this.stars;
    }

    public static Rating fromStars(int stars) {
        switch (stars) {
            case 1:
                return OneStar;
            case 2:
                return TwoStars;
            case 3:
                return ThreeStars;
            case 4:
                return FourStars;
            case 5:
                return FiveStars;
            default:
                throw new IllegalArgumentException("Invalid number of stars: " + stars);
        }
    }
}
