/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.Serializable;

public class ServiceRatingKey implements Comparable<ServiceRatingKey>, Serializable {
    private int stars;
    private long time;

    public ServiceRatingKey(int stars, long time) {
        this.stars = stars;
        this.time = time;
    }

    @Override
    public int compareTo(ServiceRatingKey o) {
        // Descending order of stars
        int cmp = Integer.compare(o.stars, this.stars);
        
        if (cmp == 0) {
            // Ascending order of time
            return Long.compare(this.time, o.time);
        }
        return cmp;
    }
}