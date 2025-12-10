/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

import dataStructures.AVLSortedMap;
import dataStructures.Comparator;
import dataStructures.DoublyLinkedList;
import dataStructures.FilterIterator;
import dataStructures.Iterator;
import dataStructures.List;
import dataStructures.Predicate;
import dataStructures.SortedMap;
import dataStructures.TwoWayIterator;
import dataStructures.TwoWayList;
import dataStructures.SepChainHashTable;
import dataStructures.SortedDoublyLinkedList;
import dataStructures.SortedList;
import dataStructures.Map;

import java.io.Serializable;

public class Area implements Serializable {
    static final long serialVersionUID = 0L;

    private String name;
    private Location[] boundingBox;
    private SortedMap<Student, Service> studentsMap;
    private List<Service> services;
    protected Area(String name, Location leftUpperBound, Location lowerRightBound) {
        this.name = name;
        this.boundingBox = new Location[] {leftUpperBound, lowerRightBound};
        this.services = new DoublyLinkedList<>();
        this.studentsMap = new AVLSortedMap<>();
    }

    public String getName() {
        return this.name;
    }

    protected Location[] getBoundingBox() {
        return this.boundingBox;
    }

    protected Service getService(String name) {
        Iterator<Service> it = this.services.iterator();

        while (it.hasNext()) {
            Service service = it.next();

            if (service.getName().equalsIgnoreCase(name)) {
                return service;
            }
        }

        return null;
    }

    protected Iterator<Service> getServices() {
        Iterator<Service> it = this.services.iterator();

        return it;
    }

    protected void addService(Service service) {
        this.services.addLast(service);
    }

    protected void addStudent(Service service, Student student) {
        student.getHome().occupyRoom();
        studentsMap.put(student, service);
    }

    protected Iterator<Student> getStudents() {
        // Change: Used AVLSortedMap instead of SortedDoublyLinkedList
        // Key: Student Name, Value: Student
        SortedMap<String, Student> allStudents = new AVLSortedMap<>();

        Iterator<Student> studentIt = this.studentsMap.keys();

        while(studentIt.hasNext()) {
            Student student = studentIt.next();
            allStudents.put(student.getName(), student);
        }

        return allStudents.values();
    }

    protected Iterator<Student> getStudentsByCountry(String country) {
        SortedList<Student> allStudents = new SortedDoublyLinkedList<Student>(new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Long.compare(s1.getCreationTime(), s2.getCreationTime());
            }
        });

        Iterator<Student> studentIt = this.studentsMap.keys();

        while(studentIt.hasNext()) {
            Student student = studentIt.next();
            allStudents.add(student);
        }

        Predicate<Student> countryFilter = (Student student) -> student.getCountry().equalsIgnoreCase(country);

        return new FilterIterator<Student>(allStudents.iterator(), countryFilter);
    }

    protected TwoWayIterator<Student> getStudents(Service service) {
        Iterator<Student> it = this.studentsMap.keys();
        TwoWayList<Student> students = new DoublyLinkedList<>();

        while(it.hasNext()) {
            Student student = it.next();

            Service studentService = this.studentsMap.get(student);

            if (studentService.equals(service)) {
                students.addLast(student);
            }
        }

        return students.twoWayiterator();
    }

    protected Student getStudent(String name) {
        Iterator<Student> it = this.getStudents();

        while (it.hasNext()) {
            Student student = it.next();

            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }

        return null;
    }

    protected Student getStudent(Student student) {
        return this.getStudent(student.getName());
    }

    //

    protected Service getStudentService(String name) {
        Student student = this.getStudent(name);

        if (student != null) {
            return this.studentsMap.get(student);
        }

        return null;
    }

    protected boolean removeStudent(String name, Service service) {
        Lodging lodging = this.getStudent(name).getHome();
        lodging.vacateRoom();

        Student student = this.getStudent(name);

        if (student == null) {
            return false;
        }

        return studentsMap.remove(student) != null;
    }

    protected void removeStudent(String name) {
        Service service = this.getStudentService(name);

        if (service == null) {
            return;
        }
        
        this.removeStudent(name, service);
    }

    protected void relocateStudent(Service toService, Student student) {
        if (toService == null || student == null) {
            throw new IllegalArgumentException("Missing destination service or student.");
        }

        if(this.getStudent(student) != null) {
            this.studentsMap.remove(student);
            student.setArrivalTimeInService();
            this.studentsMap.put(student, toService);
        }
    }

    protected void moveStudent(Student student, Lodging newHome) {
        student.getHome().vacateRoom();
        student.setHome(newHome);
        newHome.occupyRoom();
    }

    protected boolean isInArea(Location location) {
        long lat = location.getLatitude();
        long lon = location.getLongitude();

        Location[] bBox = this.getBoundingBox();

        long upperLat = bBox[0].getLatitude();
        long leftLon = bBox[0].getLongitude();

        long lowerLat = bBox[1].getLatitude();
        long rightLon = bBox[1].getLongitude();

        return lat <= upperLat && lat >= lowerLat && lon >= leftLon && lon <= rightLon;
    }

    public int hashCode() {
        return this.name.toLowerCase().hashCode();
    }
}