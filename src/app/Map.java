package app;

import java.util.List;

public class Map {
    private final String name;
    private final List<Utility> utilities;

    public Map(String name, List<Utility> utilities) {
        this.name = name;
        this.utilities = utilities;
    }

    public String getName() {
        return name;
    }

    public List<Utility> getUtilities() {
        return utilities;
    }
}
