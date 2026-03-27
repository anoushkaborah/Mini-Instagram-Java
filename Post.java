import java.util.*;

public class Post {
    private String content;
    private int likes;
    private List<String> comments;

    public Post(String content) {
        this.content = content;
        this.likes = 0;
        this.comments = new ArrayList<>();
    }

    public void like() {
        likes++;
    }

    public void addComment(String comment) {
        comments.add(comment);
    }

    @Override
    public String toString() {
        return content + " ❤️ " + likes + " 💬 " + comments.size();
    }
}