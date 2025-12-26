package entity;

public enum Mood {
    SAD("Грустный"),
    CALM("Спокойный"),
    HAPPY("Веселый");

    private String description;

    Mood(String description) {
        this.description = description;
    }
    @Override
    public String toString() {
        return description;
    }
}
