/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.Serializable;

public class ServiceDistanceKey implements Comparable<ServiceDistanceKey>, Serializable {
    private double distance;
    private long time;

    public ServiceDistanceKey(double distance, long time) {
        this.distance = distance;
        this.time = time;
    }

    @Override
    public int compareTo(ServiceDistanceKey o) {
        // Ascending distance
        int cmp = Double.compare(this.distance, o.distance);
        
        if (cmp == 0) {
            // Ascending time
            return Long.compare(this.time, o.time);
        }
        return cmp;
    }
   
    public double getDistance() {
        return distance;
    }
}