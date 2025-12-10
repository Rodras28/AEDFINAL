/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import dataStructures.Comparator;

public class Thrifty extends Student {
    private Eating cheapestEating;
    private Lodging cheapestLodging;

    protected Thrifty(String name, String country, Lodging home) {
        super(name, country, home);
        this.cheapestEating = null;
        this.cheapestLodging = home;
    }

    protected void visit(Service service) {
        if (!(service instanceof Eating)) {
            return;
        }
        
        if (this.cheapestEating == null || ((Eating) service).getMenuCost() < this.cheapestEating.getMenuCost()) {
            this.cheapestEating = (Eating) service;
        }
    }

    @Override
    protected void setHome(Lodging newHome) {
        super.setHome(newHome);
        this.cheapestLodging = (Lodging) newHome;
    }

    protected Eating getCheapestEating() {
        return this.cheapestEating;
    }

    protected Lodging getCheapestLodging() {
        return this.cheapestLodging;
    }

    protected Comparator<Service> getBestComparator() {
        return new Comparator<Service>() {
            @Override
            public int compare(Service s1, Service s2) {
                int result = 0;

                if (s1 instanceof Eating && s2 instanceof Eating) {
                    result = Integer.compare(((Eating) s1).getMenuCost(), ((Eating) s2).getMenuCost());
                } else if (s1 instanceof Lodging && s2 instanceof Lodging) {
                    result = Integer.compare(((Lodging) s1).getMonthlyCost(), ((Lodging) s2).getMonthlyCost());
                } else if (s1 instanceof Leisure && s2 instanceof Leisure) {
                    result = Integer.compare(((Leisure) s1).getFinalPriceForStudent(), ((Leisure) s2).getFinalPriceForStudent());
                } else {
                    throw new IllegalArgumentException("Cannot compare different types of services.");
                }

                if(result == 0) {
                    // Service two must come after service one if they have the same cost
                    result = 1;
                }

                return result;
            }
        };
    }
}
