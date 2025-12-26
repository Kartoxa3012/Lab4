package entity;

public enum Story {
    S1("Кот научился готовить пасту карбонара........."),
    S2("Робот влюбился в микроволновку........."),
    S3("Дух из лампы захотел отпуск........."),
    S4("Привидение боялось темноты........."),
    S5("Вампир стал веганом.........");

    private String description;

    Story(String description) {
        this.description = description;
    }
    @Override
    public String toString() {
        return description;
    }
}
