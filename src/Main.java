import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        MemoryDatabase db = new MemoryDatabase();
        Scanner scanner = new Scanner(System.in);

        System.out.println("AI Memory System Prototype");

        while (true) {

            System.out.println("\n1. Add Memory");
            System.out.println("2. Search Memory");
            System.out.println("3. Exit");

            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {

                System.out.println("Enter memory text:");
                String text = scanner.nextLine();

                List<Double> embedding = EmbeddingService.getEmbedding(text);

                db.addMemory(new MemoryEntry(text, embedding));

                System.out.println("Memory stored.");

            } else if (choice == 2) {

                System.out.println("Search query:");
                String query = scanner.nextLine();

                List<Double> queryEmbedding = EmbeddingService.getEmbedding(query);

                String result = db.search(queryEmbedding);

                System.out.println("Best Match:");
                System.out.println(result);

            } else {
                break;
            }
        }
    }
}