/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public enum Students {
    BOOKISH,
    OUTGOING,
    THRIFTY;

    public static Student createStudent(String name, String type, String country, Lodging home) {
        Students studentType;
        
        try {
            studentType = Students.valueOf(type.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
        
        switch (studentType) {
            case BOOKISH:
                return new Bookish(name, country, home);
            case OUTGOING:
                return new Outgoing(name, country, home);
            case THRIFTY:
                return new Thrifty(name, country, home);
        }

        return null;
    }

    public static String getStudentType(Student student) {
        if (student instanceof Bookish) {
            return Students.BOOKISH.toString().toLowerCase();
        } else if (student instanceof Outgoing) {
            return Students.OUTGOING.toString().toLowerCase();
        } else if (student instanceof Thrifty) {
            return Students.THRIFTY.toString().toLowerCase();
        }
            
        return null;
    }
}
