/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.Serializable;

import dataStructures.Comparator;

public abstract class Student implements Serializable, Comparable<Student> {
    static final long serialVersionUID = 0L;

    private String name;
    private String country;
    private Lodging home;
    private long creationTime;
    private long arrivalTimeInService;

    protected Student(String name, String country, Lodging home) {
        this.name = name;
        this.country = country;
        this.home = home;
        this.creationTime = System.nanoTime();
        this.arrivalTimeInService = System.nanoTime();
    }

    public String getName() {
        return this.name;
    }

    public Lodging getHome() {
        return this.home;
    }

    public long getCreationTime() {
        return this.creationTime;
    }

    protected void setHome(Lodging newHome) {
        this.home = newHome;
    }

    protected void setArrivalTimeInService() {
        this.arrivalTimeInService = System.nanoTime();
    }

    public long getArrivalTimeInService() {
        return this.arrivalTimeInService;
    }

    public String getCountry() {
        return this.country;
    }

    protected abstract void visit(Service service);

    protected abstract Comparator<Service> getBestComparator();

    @Override
    public int compareTo(Student other) {
        return Long.compare(this.getArrivalTimeInService(), other.getArrivalTimeInService());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Student other = (Student) obj;
        return this.hashCode() == other.hashCode();
    }

    public int hashCode() {
        return this.name.toLowerCase().hashCode();
    }
}
