/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import dataStructures.AVLSortedMap;
import dataStructures.Comparator; 
import dataStructures.DoublyLinkedList;
import dataStructures.FilterIterator;
import dataStructures.Iterator;
import dataStructures.List;
import dataStructures.SortedMap;
import dataStructures.TwoWayIterator;

public class TownSystem implements TownHall {
    private Area currentArea;

    public TownSystem() {
        this.currentArea = null;
    }

    public Area loadArea(String name) {
        return loadArea(name, true);
    }

    public Area loadArea(String name, boolean setCurrentArea) {
        this.saveArea();

        // Load area from file
        Area area = null;
        String DATA_FILE_NAME = String.join("_", name.split(" ")) + ".ser";

        try {
            ObjectInputStream savedState = new ObjectInputStream(new FileInputStream(DATA_FILE_NAME.toUpperCase()));

            area = (Area) savedState.readObject();
            savedState.close();
        } catch (Exception e) {
            return null;
        }

        if (setCurrentArea && area != null) {
            this.setCurrentArea(area);
        }

        return area;
    }

    public void saveArea() {
        if (this.getCurrentArea() == null) {
            return;
        }

        String DATA_FILE_NAME = String.join("_", this.getCurrentArea().getName().split(" ")) + ".ser";

        try {
            ObjectOutputStream newState = new ObjectOutputStream(new FileOutputStream(DATA_FILE_NAME.toUpperCase()));
            newState.writeObject(this.getCurrentArea());

            newState.flush();
            newState.close();
        } catch (Exception e) {
            return;
        }
    }

    public boolean areaExists(String name) {
        return this.loadArea(name, false) != null;
    }

    public boolean isValidBounds(long lat1, long lon1, long lat2, long lon2) {
        return lat1 > lat2 && lon1 < lon2;
    }

    public void createArea(String name, long lat1, long lon1, long lat2, long lon2) {
        Location location1 = new Location(lat1, lon1);
        Location location2 = new Location(lat2, lon2);
        
        Area newArea = new Area(name, location1, location2);

        this.saveArea();
        this.setCurrentArea(newArea);
        this.saveArea();
    }

    private void setCurrentArea(Area area) {
        if(area == null) {
            return;
        }

        this.currentArea = area;
    }

    public Area getCurrentArea() {
        return this.currentArea;
    }

    public Service getService(String name) {
        return this.getCurrentArea().getService(name);
    }

    public boolean serviceExists(String name) {
        return this.getService(name) != null;
    }

    public boolean isValidServiceType(String type) {
        try {
            Services.valueOf(type.toUpperCase());
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    public boolean isLocationInArea(long latitude, long longitude) {
        Location location = new Location(latitude, longitude);
        return this.getCurrentArea().isInArea(location);
    }

    public boolean isLodging(Service service) {
        return service instanceof Lodging;
    }

    public boolean isEating(Service service) {
        return service instanceof Eating;
    }

    public boolean isLeisure(Service service) {
        return service instanceof Leisure;
    }

    public boolean isVisitableService(Service service) {
        return isLeisure(service) || isEating(service);
    }

    public boolean isEatingFull(Eating eating) {
        return eating.getNumberOfSeats() <= 0;
    }

    public boolean hasStudentControl(Service service) {
        return isLodging(service) || isEating(service);
    }

    public void createService(String name, String type, int price, int value, long latitude, long longitude) {
        Location serviceLocation = new Location(latitude, longitude);
        Service newService = Services.createService(name, type, price, value, serviceLocation);
        this.getCurrentArea().addService(newService);
    }

    public Iterator<Service> getServices() {
        if (this.getCurrentArea() == null) {
            return null;
        }

        return this.getCurrentArea().getServices();
    }

    public String getServiceType(Service service) {
        return Services.getServiceType(service);
    }

    public boolean hasServicesOfType(String type) {
        Iterator<Service> servicesIt = new FilterIterator<>(this.getServices(), (Service s) -> getServiceType(s).equalsIgnoreCase(type));
        return servicesIt.hasNext();
    }

    public boolean hasServicesOfTypeWithRating(String type, int rating) {
        Iterator<Service> servicesIt = new FilterIterator<>(this.getServices(), (Service s) -> getServiceType(s).equalsIgnoreCase(type) && s.getRating().getStars() == rating);
        return servicesIt.hasNext();
    }

    public String getStudentType(Student student) {
        return Students.getStudentType(student);
    }

    public Student getStudent(String name) {
        return this.getCurrentArea().getStudent(name);
    }

    public boolean studentExists(String name) {
        return this.getStudent(name) != null;
    }

    public boolean isValidStudentType(String type) {
        try {
            Students.valueOf(type.toUpperCase());
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    public boolean isLodgingFull(Lodging lodging) {
        return lodging.getFreeRooms() <= 0;
    }

    public boolean isStudentHome(Student student, Service service) {
        return student.getHome().hashCode() == service.hashCode();
    }

    public boolean isThrifty(Student student) {
        return student instanceof Thrifty;
    }

    public boolean isOutgoing(Student student) {
        return student instanceof Outgoing;
    }

    public boolean isBookish(Student student) {
        return student instanceof Bookish;
    }

    public boolean isMoveAcceptableForThrifty(Thrifty student, Lodging newHome) {
        Lodging currentHome = student.getCheapestLodging();
        return newHome.getMonthlyCost() < currentHome.getMonthlyCost();
    }

    public Lodging getStudentHome(Student student) {
        return student.getHome();
    }

    public Iterator<Student> getStudents() {
        return this.getCurrentArea().getStudents();
    }

    public TwoWayIterator<Student> getStudents(Service service) {
        return this.getCurrentArea().getStudents(service);
    }

    public Iterator<Student> getStudentsByCountry(String country) {
        return this.getCurrentArea().getStudentsByCountry(country);
    }

    public void createStudent(String name, String type, String country, String home) {        
        Lodging lodgingHome = (Lodging) this.getService(home);
        Student newStudent = Students.createStudent(name, type, country, lodgingHome);

        this.getCurrentArea().addStudent(lodgingHome, newStudent);
        newStudent.visit(lodgingHome);
    }

    public void studentLeave(String name) {
        this.getCurrentArea().removeStudent(name);
    }

    public Service getStudentCurrentService(String studentName) {
        return this.getCurrentArea().getStudentService(studentName);
    }

    public boolean isStudentAlreadyAtService(String studentName, String serviceName) {
        Service currentService = this.getStudentCurrentService(studentName);
        Service targetService = this.getService(serviceName);
        return currentService != null && currentService.equals(targetService);
    }

    public boolean isThriftyDistracted(Student student, Service service) {
        if (!(student instanceof Thrifty) || !(service instanceof Eating)) {
            return false;
        }
        
        Thrifty thriftyStudent = (Thrifty) student;
        Eating eatingService = (Eating) service;
        
        return thriftyStudent.getCheapestEating() != null && 
               eatingService.getMenuCost() > thriftyStudent.getCheapestEating().getMenuCost();
    }

    public boolean visitorGo(String name, String serviceName) {
        Student student = this.getStudent(name);
        Service previousService = this.getCurrentArea().getStudentService(name);
        
        if(previousService instanceof Eating) {
            Eating eatingService = (Eating) previousService;
            eatingService.vacateSeat();
        }

        Service service = this.getService(serviceName);

        if(service instanceof Eating) {
            Eating eatingService = (Eating) service;
            eatingService.occupySeat();
        }

        this.getCurrentArea().relocateStudent(service, student);

        boolean distracted = isThriftyDistracted(student, service);

        student.visit(service);
        return distracted;
    }

    public void changeStudentHome(String studentName, String serviceName) {
        Student student = this.getStudent(studentName);
        Service service = this.getService(serviceName);
        Lodging newHome = (Lodging) service;
        
        this.getCurrentArea().relocateStudent(service, student);
        student.visit(newHome);
        this.getCurrentArea().moveStudent(student, newHome);
    }

    public List<String> whereIsStudent(String name) {
        Service currentService = this.getCurrentArea().getStudentService(name);
        String type = getServiceType(currentService);
        Location location = currentService.getLocation();

        List<String> result = new DoublyLinkedList<>();

        result.addLast(currentService.getName());
        result.addLast(type);
        result.addLast(Long.toString(location.getLatitude()));
        result.addLast(Long.toString(location.getLongitude()));

        return result;
    }

    public boolean hasVisitedServices(Student student) {
        if (student instanceof Outgoing) {
            Outgoing outgoingStudent = (Outgoing) student;
            return outgoingStudent.getVisitedServices().hasNext();
        } else if (student instanceof Bookish) {
            Bookish bookishStudent = (Bookish) student;
            return bookishStudent.getVisitedLeisures().hasNext();
        }
        return false;
    }

    public Iterator<Service> getServicesVisitedByStudent(String name) {
        Student student = this.getStudent(name);

        if (student instanceof Outgoing) {
            Outgoing outgoingStudent = (Outgoing) student;
            return outgoingStudent.getVisitedServices();
        } else if (student instanceof Bookish) {
            Bookish bookishStudent = (Bookish) student;
            return bookishStudent.getVisitedLeisures();
        }
        
        return null;
    }

    public boolean isValidRating(int stars) {
        return stars >= 1 && stars <= 5;
    }

    public void addReview(String serviceName, int stars, String comment) {
        Service service = this.getService(serviceName);

        Rating rating = Rating.fromStars(stars);
        Review review = new Review(rating, comment);

        service.addReview(review);
    }

    public Iterator<Service> listServicesRating() {
        SortedMap<ServiceRatingKey, Service> servicesByRating = new AVLSortedMap<>();

        Iterator<Service> servicesIt = this.getServices();

        while (servicesIt.hasNext()) {
            Service service = servicesIt.next();
            servicesByRating.put(new ServiceRatingKey(service.getRating().getStars(), service.getLastUpdatedRating()), service);
        }

        return servicesByRating.values();
    }

    public Iterator<Service> getRankedServices(String type, int rating, String studentName) {
        Service currentUserService = this.getCurrentArea().getStudentService(studentName);
        Location currentUserLocation = currentUserService.getLocation();

        SortedMap<ServiceDistanceKey, Service> servicesByDistance = new AVLSortedMap<>();
        
        Iterator<Service> it = this.getServices();
        
        while (it.hasNext()) {
            Service service = it.next();
            if (getServiceType(service).equalsIgnoreCase(type) && service.getRating().getStars() == rating) {
                double distance = service.getLocation().distanceTo(currentUserLocation);
                servicesByDistance.put(new ServiceDistanceKey(distance, service.getLastUpdatedRating()), service);
            }
        }

        Iterator<ServiceDistanceKey> keyIt = servicesByDistance.keys();
        ServiceDistanceKey firstKey = keyIt.next();
        double minDistance = firstKey.getDistance(); 

        return new FilterIterator<>(servicesByDistance.values(), (Service s) -> {
            double distance = s.getLocation().distanceTo(currentUserLocation);
            return distance == minDistance;
        });
    }

    public Iterator<Service> getServicesByTag(String tag) {
        String lowerTag = new StringUtils(tag).toLowerCase();

        return new FilterIterator<>(this.getServices(), (Service s) -> {
            Iterator<Review> reviewsIt = s.getReviews();

            while (reviewsIt.hasNext()) {
                Review review = reviewsIt.next();
                String lowerComment = new StringUtils(review.getComment()).toLowerCase();

                if(new StringUtils(lowerComment).contains(" " + lowerTag + " ") || new StringUtils(lowerComment).startsWith(lowerTag + " ") || new StringUtils(lowerComment).endsWith(" " + lowerTag) || new StringUtils(lowerComment).equalsIgnoreCase(tag)) {
                    return true;
                }
            }

            return false;
        });
    }

    public Service findBestService(String studentName, String type) {
        Student student = this.getStudent(studentName);

        Iterator<Service> servicesIt = new FilterIterator<>(this.getServices(), (Service s) -> getServiceType(s).equalsIgnoreCase(type));

        Comparator<Service> comparator = student.getBestComparator();
        Service bestService = null;

        while (servicesIt.hasNext()) {
            Service service = servicesIt.next();

            if (bestService == null) {
                bestService = service;
                continue;
            }

            int comparison = comparator.compare(service, bestService);
            if (comparison < 0) {
                bestService = service;
            }
        }

        return bestService;
    }
}