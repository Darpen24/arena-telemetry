import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.UUID;

public class RoundStore {
    private static final String HEADER = "id,finished_at,duration_ms,shots,hits";

    public static void main(String[] args) throws IOException {
        if (args.length < 1 || args.length > 2) {
            System.err.println("Usage: java java/RoundStore.java rounds.csv [storage-directory]");
            System.exit(2);
        }
        Path directory = Path.of(args.length == 2 ? args[1] : "arena-data/rounds");
        Files.createDirectories(directory);
        int saved = 0;
        int existing = 0;
        try (BufferedReader input = Files.newBufferedReader(Path.of(args[0]))) {
            if (!HEADER.equals(input.readLine())) throw new IOException("Unrecognized CSV header");
            String line;
            int lineNumber = 1;
            while ((line = input.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                String[] fields = line.split(",", -1);
                try {
                    if (fields.length != 5) throw new IllegalArgumentException("Expected five fields");
                    UUID id = UUID.fromString(fields[0]);
                    Instant finished = Instant.parse(fields[1]);
                    int duration = Integer.parseInt(fields[2]);
                    int shots = Integer.parseInt(fields[3]);
                    int hits = Integer.parseInt(fields[4]);
                    if (duration != 20000 || hits < 0 || shots < hits || shots > 10000) {
                        throw new IllegalArgumentException("Invalid round counters");
                    }
                    String csv = HEADER + "\n" + id + "," + finished + "," + duration + "," + shots + "," + hits + "\n";
                    Path output = directory.resolve(id + ".csv");
                    try {
                        Files.writeString(output, csv, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
                        saved++;
                    } catch (FileAlreadyExistsException duplicate) {
                        if (!csv.equals(Files.readString(output))) throw new IOException("Conflicting round ID " + id);
                        existing++;
                    }
                } catch (RuntimeException invalid) {
                    throw new IOException("Invalid round on line " + lineNumber, invalid);
                }
            }
        }
        System.out.printf("Saved %d round(s), skipped %d existing round(s) in %s%n", saved, existing, directory.toAbsolutePath());
    }
}
