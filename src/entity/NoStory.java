package entity;

public class NoStory extends Exception {
    private StoryTeller storyTeller;
    public NoStory(StoryTeller storyTeller) {
        super();
        this.storyTeller = storyTeller;
    }

    @Override
    public String getMessage() {
        return storyTeller.getName(storyTeller)+ ": " + " а нет, увы, мне нечего вам рассказать";
    }
}
