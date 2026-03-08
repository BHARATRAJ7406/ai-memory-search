import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

import org.json.*;

public class EmbeddingService {

    private static final String API_KEY = "YOUR_OPENAI_API_KEY";

    public static List<Double> getEmbedding(String text) throws Exception {

        URL url = new URL("https://api.openai.com/v1/embeddings");

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String body = "{ \"model\": \"text-embedding-3-small\", \"input\": \"" + text + "\" }";

        OutputStream os = conn.getOutputStream();
        os.write(body.getBytes());
        os.close();

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();

        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        JSONObject json = new JSONObject(response.toString());
        JSONArray embeddingArray = json.getJSONArray("data")
                                       .getJSONObject(0)
                                       .getJSONArray("embedding");

        List<Double> embedding = new ArrayList<>();

        for (int i = 0; i < embeddingArray.length(); i++) {
            embedding.add(embeddingArray.getDouble(i));
        }

        return embedding;
    }
}