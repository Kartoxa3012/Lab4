package entity;

public enum Gender {
    MALE("Мужчина"),
    FEMALE("Женщина");

    private String description;

    Gender(String description) {
        this.description = description;
    }
    @Override
    public String toString() {
        return description;
    }
}
