/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
import java.util.Scanner;
import Town.*;
import dataStructures.*;

public class Main {
    /**
     * Constants used to print messages.
     */
    private static final String UNKNOWN_COMMAND = "Unknown Command. Type help to see available commands.";
    private static final String BOUNDS_NOT_DEFINED = "System bounds not defined.";
    private static final String BYE = "Bye!";
    private static final String BOUNDS_ALREADY_EXISTS = "Bounds already exists. Please load it!";
    private static final String INVALID_BOUNDS = "Invalid bounds.";
    private static final String INVALID_LOCATION = "Invalid location!";
    private static final String INVALID_SERVICE_TYPE = "Invalid service type!";
    private static final String INVALID_STUDENT_TYPE = "Invalid student type!";
    private static final String INVALID_EVALUATION = "Invalid evaluation!";
    private static final String INVALID_STARS = "Invalid stars!";
    private static final String INVALID_ORDER = "This order does not exists!";
    private static final String NO_SERVICES_YET = "No services yet!";
    private static final String NO_STUDENTS_YET = "No students yet!";
    private static final String NO_SERVICES_IN_SYSTEM = "No services in the system.";
    private static final String NO_SERVICES_WITH_TAG = "There are no services with this tag!";
    private static final String ALREADY_THERE = "Already there!";
    private static final String EVALUATION_REGISTERED = "Your evaluation has been registered!";
    private static final String SERVICES_SORTED = "Services sorted in descending order";

    /**
     * Templates used to print messages.
     */
    private static final String HELP_TEMPLATE = "%s - %s\n";
    private static final String AREA_CREATED_TEMPLATE = "%s created.\n";
    private static final String AREA_SAVED_TEMPLATE = "%s saved.\n";
    private static final String AREA_LOADED_TEMPLATE = "%s loaded.\n";
    private static final String BOUNDS_NOT_FOUND_TEMPLATE = "Bounds %s does not exists.\n";
    private static final String SERVICE_CREATED_TEMPLATE = "%s %s added.\n";
    private static final String SERVICE_LISTING_TEMPLATE = "%s: %s (%d, %d).\n";
    private static final String SERVICE_ALREADY_EXISTS_TEMPLATE = "%s already exists!\n";
    private static final String SERVICE_NOT_FOUND_TEMPLATE = "%s does not exist!\n";
    private static final String SERVICE_NOT_VISITABLE_TEMPLATE = "%s is not a valid service!\n";
    private static final String SERVICE_NO_STUDENT_CONTROL_TEMPLATE = "%s does not control student entry and exit!\n";
    private static final String SERVICE_RATING_TEMPLATE = "%s: %s\n";
    private static final String SERVICE_TAG_TEMPLATE = "%s %s\n";
    private static final String SERVICE_NAME_TEMPLATE = "%s\n";
    private static final String STUDENT_CREATED_TEMPLATE = "%s added.\n";
    private static final String STUDENT_NOT_FOUND_TEMPLATE = "%s does not exist!\n";
    private static final String STUDENT_LEFT_TEMPLATE = "%s has left.\n";
    private static final String STUDENT_LISTING_TEMPLATE = "%s: %s at %s.\n";
    private static final String STUDENT_LOCATION_TEMPLATE = "%s is at %s %s (%s, %s).\n";
    private static final String STUDENT_ALREADY_EXISTS_TEMPLATE = "%s already exists!\n";
    private static final String STUDENT_IS_THRIFTY_TEMPLATE = "%s is thrifty!\n";
    private static final String STUDENT_NO_VISITED_TEMPLATE = "%s has not visited any locations!\n";
    private static final String STUDENT_NOW_AT_TEMPLATE = "%s is now at %s.";
    private static final String STUDENT_DISTRACTED_TEMPLATE = " %s is distracted!\n";
    private static final String STUDENT_HOME_CHANGED_TEMPLATE = "lodging %s is now %s's home. %s is at home.\n";
    private static final String STUDENT_ALREADY_HOME_TEMPLATE = "That is %s's home!\n";
    private static final String STUDENT_MOVE_NOT_ACCEPTABLE_TEMPLATE = "Move is not acceptable for %s!\n";
    private static final String SERVICE_STUDENT_LISTING_TEMPLATE = "%s: %s\n";
    private static final String LODGING_NOT_FOUND_TEMPLATE = "lodging %s does not exist!\n";
    private static final String LODGING_FULL_TEMPLATE = "lodging %s is full!\n";
    private static final String EATING_FULL_TEMPLATE = "eating %s is full!\n";
    private static final String UNKNOWN_SERVICE_TEMPLATE = "Unknown %s!\n";
    private static final String NO_STUDENTS_FROM_TEMPLATE = "No students from %s!\n";
    private static final String NO_STUDENTS_ON_SERVICE_TEMPLATE = "No students on %s!\n";
    private static final String NO_SERVICES_OF_TYPE_TEMPLATE = "No %s services!\n";
    private static final String NO_SERVICES_OF_TYPE_WITH_RATING_TEMPLATE = "No %s services with average!\n";
    private static final String RANKED_SERVICES_HEADER_TEMPLATE = "%s services closer with %d average\n";

    /**
     * The entry point of the program. It creates a TownHall object and calls the commandInterpreter method.
     *
     * @return void.
     */
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        TownHall sys = new TownSystem();

        commandInterpreter(in, sys);

        in.close();
        return;
    }

    protected static String getName(String[] args, int startIndex) {
        String[] nameList = new String[args.length - startIndex];
        System.arraycopy(args, startIndex, nameList, 0, args.length - startIndex);

        return String.join(" ", nameList);
    }

    /**
     * Gets commands from the user and executes them.
     *
     * @param in  Scanner object used to get user input.
     * @param sys TownHall object used to execute the commands.
     * @return void.
     */
    public static void commandInterpreter(Scanner in, TownHall sys) {
        String line;

        Command command;
        do {
            command = null;

            line = "";
            while (line.equals("")) {
                line = in.nextLine();
            }

            String[] args = line.split(" ");

            for (int i = 0; i < args.length; i++) {
                try {
                    command = Command.valueOf(args[i].toUpperCase());

                    String[] newArgs = new String[args.length - i];
                    System.arraycopy(args, i, newArgs, 0, args.length - i);

                    args = newArgs;
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println(UNKNOWN_COMMAND);
                }
            }

            if (command != null) {
                executeCommand(args, sys, in, command);
            }
        } while (command == null || !command.equals(Command.EXIT));

        return;
    }

    /**
     * Executes the command based on its identifier. It calls the corresponding method in the TownHall object.
     *
     * @return void.
     */
    public static void executeCommand(String[] args, TownHall sys, Scanner in, Command command) {
        switch (command) {
            case BOUNDS -> bounds(args, sys); //
            case SAVE -> save(sys); //
            case LOAD -> load(args, sys); //
            case SERVICE -> service(args, sys); //
            case SERVICES -> services(sys); //
            case STUDENT -> student(args, sys, in); //
            case LEAVE -> leave(args, sys); //
            case STUDENTS -> students(args, sys); //
            case GO -> go(args, sys, in); //
            case MOVE -> move(args, sys, in);
            case WHERE -> where(args, sys); //
            case USERS -> users(args, sys); //
            case VISITED -> visited(args, sys); //
            case STAR -> star(args, sys, in); //
            case RANKING -> ranking(sys); //
            case RANKED -> ranked(args, sys); //
            case TAG -> tag(args, sys); //
            case FIND -> find(args, sys, in);
            case EXIT -> exit(sys); //
            case HELP -> help(); //
        }
        return;
    }

    public static void bounds(String[] args, TownHall sys) {
        long lat1 = Long.parseLong(args[1]);
        long lon1 = Long.parseLong(args[2]);
        long lat2 = Long.parseLong(args[3]);
        long lon2 = Long.parseLong(args[4]);

        String name = getName(args, 5);

        if (sys.areaExists(name)) {
            System.out.println(BOUNDS_ALREADY_EXISTS);
            return;
        }

        if (!sys.isValidBounds(lat1, lon1, lat2, lon2)) {
            System.out.println(INVALID_BOUNDS);
            return;
        }

        sys.createArea(name, lat1, lon1, lat2, lon2);

        System.out.printf(AREA_CREATED_TEMPLATE, name);
    }

    public static void save(TownHall sys) {
        if (sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

         sys.saveArea();

        System.out.printf(AREA_SAVED_TEMPLATE, sys.getCurrentArea().getName());
    }

    public static void load(String[] args, TownHall sys) {
        String name = getName(args, 1);
        Area area = sys.loadArea(name);

        if (area == null) {
            System.out.printf(BOUNDS_NOT_FOUND_TEMPLATE, name);
            return;
        }

        System.out.printf(AREA_LOADED_TEMPLATE, sys.getCurrentArea().getName());
    }

    public static void service(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String name = getName(args, 6);
        String type = args[1].toLowerCase();

        long latitude = Long.parseLong(args[2]);
        long longitude = Long.parseLong(args[3]);

        int price = Integer.parseInt(args[4]);
        int value = Integer.parseInt(args[5]);

        if (!sys.isLocationInArea(latitude, longitude)) {
            System.out.println(INVALID_LOCATION);
            return;
        }

        if (!sys.isValidServiceType(type)) {
            System.out.println(INVALID_SERVICE_TYPE);
            return;
        }

        if (sys.serviceExists(name)) {
            System.out.printf(SERVICE_ALREADY_EXISTS_TEMPLATE, sys.getService(name).getName());
            return;
        }

        try {
            sys.createService(name, type, price, value, latitude, longitude);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.printf(SERVICE_CREATED_TEMPLATE, type, name);
    }

    public static void services(TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        Iterator<Service> services = sys.getServices();

        if (!services.hasNext()) {
            System.out.println(NO_SERVICES_YET);
            return;
        }

        while (services.hasNext()) {
            Service service = services.next();
            System.out.printf(SERVICE_LISTING_TEMPLATE, service.getName(), sys.getServiceType(service), service.getLocation().getLatitude(), service.getLocation().getLongitude());
        }
    }

    public static void student(String[] args, TownHall sys, Scanner in) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String type = args[1];

        String name = in.nextLine();
        String country = in.nextLine();
        String home = in.nextLine();

        Service homeService = sys.getService(home);

        if (homeService == null || !sys.isLodging(homeService)) {
            System.out.printf(LODGING_NOT_FOUND_TEMPLATE, home);
            return;
        }

        if (!sys.isValidStudentType(type)) {
            System.out.println(INVALID_STUDENT_TYPE);
            return;
        }

        Lodging lodgingHome = (Lodging) homeService;

        if (sys.isLodgingFull(lodgingHome)) {
            System.out.printf(LODGING_FULL_TEMPLATE, home);
            return;
        }

        if (sys.studentExists(name)) {
            System.out.printf(STUDENT_ALREADY_EXISTS_TEMPLATE, sys.getStudent(name).getName());
            return;
        }

        sys.createStudent(name, type, country, home);

        System.out.printf(STUDENT_CREATED_TEMPLATE, name);
    }

    public static void leave(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String studentName = getName(args, 1);

        Student student = sys.getStudent(studentName);

        if (student == null) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, studentName);
            return;
        }

        sys.studentLeave(studentName);

        System.out.printf(STUDENT_LEFT_TEMPLATE, student.getName());
    }

    public static void students(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        Iterator<Student> students;
        String country = getName(args, 1);

        if (country.equals("all")) {
            students = sys.getStudents();

            if (!students.hasNext()) {
                System.out.println(NO_STUDENTS_YET);
                return;
            }
        } else {
            students = sys.getStudentsByCountry(country);

            if (!students.hasNext()) {
                System.out.printf(NO_STUDENTS_FROM_TEMPLATE, country);
                return;
            }
        }

        while (students.hasNext()) {
            Student student = students.next();
            List<String> locationInfo = sys.whereIsStudent(student.getName());
            System.out.printf(STUDENT_LISTING_TEMPLATE, student.getName(), sys.getStudentType(student), locationInfo.getFirst());
        }
    }

    public static void go(String[] args, TownHall sys, Scanner in) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String name = getName(args, 1);
        String serviceName = in.nextLine();

        Service service = sys.getService(serviceName);

        if (service == null) {
            System.out.printf(UNKNOWN_SERVICE_TEMPLATE, serviceName);
            return;
        }

        if (!sys.studentExists(name)) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, name);
            return;
        }

        if (!sys.isVisitableService(service)) {
            System.out.printf(SERVICE_NOT_VISITABLE_TEMPLATE, serviceName);
            return;
        }

        if (sys.isStudentAlreadyAtService(name, serviceName)) {
            System.out.println(ALREADY_THERE);
            return;
        }

        if (sys.isEating(service) && sys.isEatingFull((Eating) service)) {
            System.out.printf(EATING_FULL_TEMPLATE, serviceName);
            return;
        }

        boolean distracted = sys.visitorGo(name, serviceName);

        System.out.printf(STUDENT_NOW_AT_TEMPLATE, sys.getStudent(name).getName(), sys.getService(serviceName).getName());
        
        if(distracted) {
            System.out.printf(STUDENT_DISTRACTED_TEMPLATE, sys.getStudent(name).getName());
            return;
        } else {
            System.out.printf("\n");
        }
    }

    public static void move(String[] args, TownHall sys, Scanner in) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String name = getName(args, 1);
        String serviceName = in.nextLine();

        Service service = sys.getService(serviceName);

        if (service == null || !sys.isLodging(service)) {
            System.out.printf(LODGING_NOT_FOUND_TEMPLATE, serviceName);
            return;
        }

        Student student = sys.getStudent(name);

        if (student == null) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, name);
            return;
        }

        if (sys.isStudentHome(student, service)) {
            System.out.printf(STUDENT_ALREADY_HOME_TEMPLATE, student.getName());
            return;
        }

        Lodging newHome = (Lodging) service;

        if (sys.isLodgingFull(newHome)) {
            System.out.printf(LODGING_FULL_TEMPLATE, newHome.getName());
            return;
        }

        if (sys.isThrifty(student) && !sys.isMoveAcceptableForThrifty((Thrifty) student, newHome)) {
            System.out.printf(STUDENT_MOVE_NOT_ACCEPTABLE_TEMPLATE, student.getName());
            return;
        }

        sys.changeStudentHome(name, serviceName);

        System.out.printf(STUDENT_HOME_CHANGED_TEMPLATE, sys.getService(serviceName).getName(), sys.getStudent(name).getName(), sys.getStudent(name).getName());
    }

    public static void where(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String name = getName(args, 1);

        if (!sys.studentExists(name)) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, name);
            return;
        }

        List<String> locationInfo = sys.whereIsStudent(name);

        System.out.printf(STUDENT_LOCATION_TEMPLATE, sys.getStudent(name).getName(), locationInfo.get(0), locationInfo.get(1), locationInfo.get(2), locationInfo.get(3));
    }

    public static void users(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String order = args[1];

        if (!order.equals(">") && !order.equals("<")) {
            System.out.println(INVALID_ORDER);
            return;
        }

        String serviceName = getName(args, 2);
        Service service = sys.getService(serviceName);

        if (service == null) {
            System.out.printf(SERVICE_NOT_FOUND_TEMPLATE, serviceName);
            return;
        }

        if (!(service instanceof Lodging) && !(service instanceof Eating)) {
            System.out.printf(SERVICE_NO_STUDENT_CONTROL_TEMPLATE, sys.getService(serviceName).getName());
            return;
        }

        TwoWayIterator<Student> students = sys.getStudents(service);

        if(!students.hasNext()) {
            System.out.printf(NO_STUDENTS_ON_SERVICE_TEMPLATE, sys.getService(serviceName).getName());
            return;
        }

        if (order.equals("<")) {
            students.fullForward();

            while (students.hasPrevious()) {
                Student student = students.previous();
                System.out.printf(SERVICE_STUDENT_LISTING_TEMPLATE, student.getName(), sys.getStudentType(student));
            }
            return;
        } else {
            while (students.hasNext()) {
                Student student = students.next();
                System.out.printf(SERVICE_STUDENT_LISTING_TEMPLATE, student.getName(), sys.getStudentType(student));
            }
        }
    }

    public static void visited(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String studentName = getName(args, 1);

        if (!sys.studentExists(studentName)) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, studentName);
            return;
        }

        Student student = sys.getStudent(studentName);

        if (sys.isThrifty(student)) {
            System.out.printf(STUDENT_IS_THRIFTY_TEMPLATE, student.getName());
            return;
        }

        if (!sys.hasVisitedServices(student)) {
            System.out.printf(STUDENT_NO_VISITED_TEMPLATE, student.getName());
            return;
        }

        Iterator<Service> services = sys.getServicesVisitedByStudent(studentName);

        while (services.hasNext()) {
            Service service = services.next();
            System.out.printf(SERVICE_NAME_TEMPLATE, service.getName());
        }
    }

    public static void star(String[] args, TownHall sys, Scanner in) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        int stars = Integer.parseInt(args[1]);
        String serviceName = getName(args, 2);
        String comment = in.nextLine();

        if (!sys.isValidRating(stars)) {
            System.out.println(INVALID_EVALUATION);
            return;
        }

        if (!sys.serviceExists(serviceName)) {
            System.out.printf(SERVICE_NOT_FOUND_TEMPLATE, serviceName);
            return;
        }

        sys.addReview(serviceName, stars, comment);

        System.out.println(EVALUATION_REGISTERED);
    }

    public static void ranking(TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        Iterator<Service> services = sys.listServicesRating();

        if(!services.hasNext()) {
            System.out.println(NO_SERVICES_IN_SYSTEM);
            return;
        }

        System.out.println(SERVICES_SORTED);
        while (services.hasNext()) {
            Service service = services.next();
            System.out.printf(SERVICE_RATING_TEMPLATE, service.getName(), Integer.toString(service.getRating().getStars()));
        }
    }

    public static void ranked(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String type = args[1].toLowerCase();
        int rating = Integer.parseInt(args[2]);
        String studentName = getName(args, 3);

        if (!sys.isValidRating(rating)) {
            System.out.println(INVALID_STARS);
            return;
        }

        if (!sys.studentExists(studentName)) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, studentName);
            return;
        }

        if (!sys.isValidServiceType(type)) {
            System.out.println(INVALID_SERVICE_TYPE);
            return;
        }

        if (!sys.hasServicesOfType(type)) {
            System.out.printf(NO_SERVICES_OF_TYPE_TEMPLATE, type);
            return;
        }

        if (!sys.hasServicesOfTypeWithRating(type, rating)) {
            System.out.printf(NO_SERVICES_OF_TYPE_WITH_RATING_TEMPLATE, type);
            return;
        }

        Iterator<Service> services = sys.getRankedServices(type, rating, studentName);

        System.out.printf(RANKED_SERVICES_HEADER_TEMPLATE, type, rating);

        while (services.hasNext()) {
            Service service = services.next();
            System.out.printf(SERVICE_NAME_TEMPLATE, service.getName());
        }
    }

    public static void tag(String[] args, TownHall sys) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String tag = args[1];
        Iterator<Service> services = sys.getServicesByTag(tag);

        if(!services.hasNext()) {
            System.out.println(NO_SERVICES_WITH_TAG);
            return;
        }

        while (services.hasNext()) {
            Service service = services.next();
            System.out.printf(SERVICE_TAG_TEMPLATE, sys.getServiceType(service), service.getName());
        }
    }

    public static void find(String[] args, TownHall sys, Scanner in) {
        if(sys.getCurrentArea() == null) {
            System.out.println(BOUNDS_NOT_DEFINED);
            return;
        }

        String studentName = getName(args, 1);
        String type = in.nextLine();

        if (!sys.isValidServiceType(type)) {
            System.out.println(INVALID_SERVICE_TYPE);
            return;
        }

        if (!sys.studentExists(studentName)) {
            System.out.printf(STUDENT_NOT_FOUND_TEMPLATE, studentName);
            return;
        }

        if (!sys.hasServicesOfType(type)) {
            System.out.printf(NO_SERVICES_OF_TYPE_TEMPLATE, type);
            return;
        }

        Service service = sys.findBestService(studentName, type);

        System.out.printf(SERVICE_NAME_TEMPLATE, service.getName());
    }

    public static void help() {
        for (Command cmd : Command.values()) {
            System.out.printf(HELP_TEMPLATE, cmd.name().toLowerCase(), cmd.getDescription());
        }
    }

    /**
     * Handles the "exit" command. It ends the program execution.
     *
     * @return void.
     */
    public static void exit(TownHall sys) {
        sys.saveArea();
        System.out.println(BYE);
    }
}