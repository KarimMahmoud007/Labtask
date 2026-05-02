package Model;

public class Comment {
    private String username;
    private String text;

    public Comment(String u, String t) {
        username = u;
        text = t;
    }

    public void SetName(String n) {
        username = n;
    }

    public void SetText(String t) {
        text =t ;
    }

    public String GetName() {
        return username;
    }

    public String GetText() {
        return text;
    }
}
