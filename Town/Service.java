/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.Serializable;

import dataStructures.DoublyLinkedList;
import dataStructures.Iterator;
import dataStructures.List;
public abstract class Service implements Serializable {
    static final long serialVersionUID = 0L;

    private String name;
    private Location location;
    private List<Review> reviews;
    private Rating avgRating;
    private long prevLastUpdatedRating;
    private long lastUpdatedRating;

    protected Service(String name, Location location) {
        this.name = name;
        this.location = location;
        this.reviews = new DoublyLinkedList<>();
        this.avgRating = Rating.fromStars(4);
        this.prevLastUpdatedRating = System.nanoTime();
        this.lastUpdatedRating = System.nanoTime();
    }

    private Rating calculateAvgRating() {
        int totalStars = 4;
        int reviewCount = 1;

        Iterator<Review> it = this.reviews.iterator();

        if (!it.hasNext()) {
            return Rating.fromStars(4);
        }

        while (it.hasNext()) {
            Review review = it.next();
            totalStars += review.getRating().getStars();
            reviewCount++;
        }

        int avgStars = Math.round((float) totalStars / reviewCount);

        return Rating.fromStars(avgStars);
    }

    protected void addReview(Review review) {
        this.reviews.addLast(review);
        Rating newAvgRating = this.calculateAvgRating();

        if(!newAvgRating.equals(this.avgRating)) {
            this.avgRating = newAvgRating;
            this.prevLastUpdatedRating = this.lastUpdatedRating;
            this.lastUpdatedRating = System.nanoTime();
        }
    }

    public String getName() {
        return this.name;
    }

    public Rating getRating() {
        return this.avgRating;
    }

    public long getTimeInRating() {
        return this.lastUpdatedRating - this.prevLastUpdatedRating;
    }

    public long getLastUpdatedRating() {
        return this.lastUpdatedRating;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public Iterator<Review> getReviews() {
        return this.reviews.iterator();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof Service)) {
            return false;
        }

        Service otherService = (Service) other;
        return this.hashCode() == otherService.hashCode();
    }

    public int hashCode() {
        return this.name.toLowerCase().hashCode();
    }
}
