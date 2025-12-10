/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.Serializable;

public class Location implements Serializable {
    static final long serialVersionUID = 0L;

    private long latitude;
    private long longitude;

    protected Location(long latitude, long longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public long getLatitude() {
        return this.latitude;
    }

    public long getLongitude() {
        return this.longitude;
    }

    protected double distanceTo(Location otherLocation) {
        return Math.abs(this.latitude - otherLocation.latitude) + Math.abs(this.longitude - otherLocation.longitude);
    }

    public int hashCode() {
        return (int) (this.latitude * this.longitude);
    }
}
