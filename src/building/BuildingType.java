package building;

public enum BuildingType {
    COMMERCIAL("Комерческое помещение"),
    GOVERMENT("Государственное учреждение"),
    POLICE_STATION("Полицейский участок"),
    HOUSE("Жилой дом"),
    HOSPITAL("Больница");

    private String description;

    BuildingType(String description) {
        this.description = description;
    }
    @Override
    public String toString() {
        return description;
    }
}
