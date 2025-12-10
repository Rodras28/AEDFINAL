/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import dataStructures.Comparator;
import dataStructures.DoublyLinkedList;
import dataStructures.Iterator;
import dataStructures.List;

public class Bookish extends Student {
    private List<Service> visitedLeisures;

    protected Bookish(String name, String country, Lodging home) {
        super(name, country, home);
        this.visitedLeisures = new DoublyLinkedList<>();
    }

    @Override
    protected void visit(Service service) {
        if (!(service instanceof Leisure) || this.visitedLeisures.indexOf(service) != -1) {
            return;
        }
        
        this.visitedLeisures.addLast((Leisure) service);
    }

    protected Iterator<Service> getVisitedLeisures() {
        return visitedLeisures.iterator();
    }

    protected Comparator<Service> getBestComparator() {
        return new Comparator<Service>() {
            @Override
            public int compare(Service s1, Service s2) {
                int ratingComparison = Integer.compare(s1.getRating().getStars(), s2.getRating().getStars());
                if (ratingComparison != 0) {
                    return -ratingComparison;
                }

                int timeComparison = Long.compare(s1.getLastUpdatedRating(), s2.getLastUpdatedRating());
                if (timeComparison != 0) {
                    return timeComparison;
                }

                return 0;
            }
        };
    }
}
