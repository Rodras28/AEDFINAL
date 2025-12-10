/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import dataStructures.Iterator;
import dataStructures.TwoWayIterator;
import dataStructures.List;

public interface TownHall {
    Area loadArea(String name);
    void saveArea();
    void createArea(String name, long lat1, long lon1, long lat2, long lon2);
    Area getCurrentArea();
    boolean areaExists(String name);
    boolean isValidBounds(long lat1, long lon1, long lat2, long lon2);

    void createService(String name, String type, int price, int value, long latitude, long longitude);
    Service getService(String name);
    Iterator<Service> getServices();
    String getServiceType(Service service);
    boolean isValidServiceType(String type);
    boolean isLocationInArea(long latitude, long longitude);
    boolean serviceExists(String name);
    boolean isLodging(Service service);
    boolean isEating(Service service);
    boolean isLeisure(Service service);
    boolean isVisitableService(Service service);
    boolean isEatingFull(Eating eating);
    boolean hasStudentControl(Service service);

    Student getStudent(String name);
    String getStudentType(Student student);
    Iterator<Student> getStudentsByCountry(String country);
    Iterator<Student> getStudents();
    TwoWayIterator<Student> getStudents(Service service);
    void createStudent(String name, String type, String country, String home);
    void studentLeave(String name);
    Lodging getStudentHome(Student student);
    boolean studentExists(String name);
    boolean isValidStudentType(String type);
    boolean isLodgingFull(Lodging lodging);
    boolean isStudentHome(Student student, Service service);
    boolean isThrifty(Student student);
    boolean isOutgoing(Student student);
    boolean isBookish(Student student);
    boolean isMoveAcceptableForThrifty(Thrifty student, Lodging newHome);

    boolean visitorGo(String name, String serviceName);
    void changeStudentHome(String studentName, String serviceName);
    List<String> whereIsStudent(String name);
    Service getStudentCurrentService(String studentName);
    boolean isStudentAlreadyAtService(String studentName, String serviceName);
    boolean isThriftyDistracted(Student student, Service service);

    Iterator<Service> getServicesVisitedByStudent(String name);
    boolean hasVisitedServices(Student student);

    void addReview(String serviceName, int stars, String comment);
    Iterator<Service> listServicesRating();
    boolean isValidRating(int stars);

    Iterator<Service> getRankedServices(String type, int rating, String studentName);
    boolean hasServicesOfType(String type);
    boolean hasServicesOfTypeWithRating(String type, int rating);

    Iterator<Service> getServicesByTag(String tag);

    Service findBestService(String studentName, String type);
}
