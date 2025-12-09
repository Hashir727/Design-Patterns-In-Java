package Prototype;

public class Document implements Cloneable {
    String content;

    public Document(String content) { this.content = content; }

    @Override
    public Document clone(){
        return (Document) super.clone();
    }
}
