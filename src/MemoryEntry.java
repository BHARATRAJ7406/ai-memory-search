import java.util.List;

public class MemoryEntry {

    private String text;
    private List<Double> embedding;

    public MemoryEntry(String text, List<Double> embedding) {
        this.text = text;
        this.embedding = embedding;
    }

    public String getText() {
        return text;
    }

    public List<Double> getEmbedding() {
        return embedding;
    }
}