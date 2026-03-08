import java.util.*;

public class MemoryDatabase {

    private List<MemoryEntry> memories = new ArrayList<>();

    public void addMemory(MemoryEntry entry) {
        memories.add(entry);
    }

    public String search(List<Double> queryEmbedding) {

        double bestScore = -1;
        String bestMatch = "";

        for (MemoryEntry memory : memories) {

            double score = cosineSimilarity(queryEmbedding, memory.getEmbedding());

            if (score > bestScore) {
                bestScore = score;
                bestMatch = memory.getText();
            }
        }

        return bestMatch;
    }

    private double cosineSimilarity(List<Double> a, List<Double> b) {

        double dot = 0;
        double normA = 0;
        double normB = 0;

        for (int i = 0; i < a.size(); i++) {
            dot += a.get(i) * b.get(i);
            normA += Math.pow(a.get(i), 2);
            normB += Math.pow(b.get(i), 2);
        }

        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}