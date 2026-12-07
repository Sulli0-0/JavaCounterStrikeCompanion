package app;

public class Utility {
    private String name;
    private String description;
    private String site;
    private String aim;
    private String position;

    public Utility(String name, String description, String site, String aim, String position) {
        this.name = name;
        this.description = description;
        this.site = site;
        this.aim = aim;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSite() {
        return site;
    }

    public String getAim() {
        return aim;
    }

    public String getPosition() {
        return position;
    }
}
