/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.Serializable;

public class Review implements Serializable {
    static final long serialVersionUID = 0L;

    private Rating rating;
    private String comment;

    protected Review(Rating rating, String comment) {
        this.rating = rating;
        this.comment = comment;
    }

    protected Rating getRating() {
        return this.rating;
    }

    protected String getComment() {
        return this.comment;
    }
}
