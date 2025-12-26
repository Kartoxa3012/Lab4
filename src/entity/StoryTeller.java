package entity;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StoryTeller extends Shorty {
    public StoryTeller(String name, double weight, int height, Mood mood, Gender gender) {
        super(name, weight, height, mood, gender);
    }
    public void tellStory(StoryTeller storyTeller){
        StorySelector storySelector = new StorySelector();
        List<Story> stories = storySelector.stories();
        System.out.println(storyTeller.getName(storyTeller) + ":" + " хочу рассказать вам парочку историй");
        System.out.println();
        try {
            storyChecker(stories, storyTeller);
        } catch (NoStory e) {
            System.out.println(e.getMessage());
        }

    }
    private void storyChecker(List stories, StoryTeller storyTeller) throws NoStory {
        if (stories.isEmpty()) {
            throw new NoStory(storyTeller);
        }
        for (int i = 0; i < stories.size(); i++) {
            System.out.println("\n=== История " + (i + 1) + " ===");
            System.out.println(stories.get(i));
            System.out.println();
        }
    }
}

