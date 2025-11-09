import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Datei implements AutoCloseable {
    private final BufferedReader reader;

    private Datei(BufferedReader reader) {
        this.reader = reader;
    }

    public static Datei openFile(String path) throws IOException {
        BufferedReader br = Files.newBufferedReader(Path.of(path));
        return new Datei(br);
    }

    public Integer nextInt() {
        try {
            String line = reader.readLine();
            if (line != null) return Integer.parseInt(line.trim());
            else return null;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void close() throws Exception {
        reader.close();
    }
}
