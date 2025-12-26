package entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public record StorySelector(List<Story> stories) {
    StorySelector(Random r){
        this(new ArrayList<>());
        for (Story s: Story.values())
            if (r.nextBoolean()) stories.add(s);
    }
    public StorySelector() {this(new Random()); }
}
