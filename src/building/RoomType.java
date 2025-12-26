package building;

public enum RoomType {
    TAKELAGE("Такелажная комната"),
    KITCHEN("Кухня"),
    BEDROOM("Спальня"),
    BATHROOM("Ванная комната");

    private String description;

    RoomType(String description) {
        this.description = description;
    }
    @Override
    public String toString() {
        return description;
    }
}
