public class Story {
    private String text;

    public Story(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "Story: " + text;
    }
}