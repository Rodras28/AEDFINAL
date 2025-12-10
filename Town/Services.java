/**
 * @author João Francisco Barata (68004) jf.barata@campus.fct.unl.pt
 * @author Rodrigo Pinheiro (69067) rse.pinheiro@campus.fct.unl.pt
 */
package Town;

public enum Services {
    LODGING,
    EATING,
    LEISURE;

    public static Service createService(String name, String type, int price, int value, Location location) {
        Services service;

        try {
            service = Services.valueOf(type.toUpperCase());
        } catch(IllegalArgumentException e) {
            return null;
        }

        switch (service) {
            case LODGING:
                Lodging.checkRequirements(price, value);

                return new Lodging(name, location, price, value);
            case EATING:
                Eating.checkRequirements(price, value);

                return new Eating(name, location, price, value);
            case LEISURE:
                Leisure.checkRequirements(price, value);

                return new Leisure(name, location, price, value);
        }

        return null;
    }

    public static String getServiceType(Service service) {
        if (service instanceof Lodging) {
            return Services.LODGING.toString().toLowerCase();
        } else if (service instanceof Eating) {
            return Services.EATING.toString().toLowerCase();
        } else if (service instanceof Leisure) {
            return Services.LEISURE.toString().toLowerCase();
        }
        
        return null;
    }
}
