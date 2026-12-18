import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class RecoveryService {
    private final Map<Integer, String> restoredLines = new HashMap<>();

    private void readCompressedFileToMap(String compressedFileName) {
        this.restoredLines.clear();

        try (Scanner scanner = new Scanner(new File(compressedFileName), StandardCharsets.UTF_8)) {
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String currentLine = scanner.nextLine();
                int separatorIndex = currentLine.lastIndexOf("/|\\");
                if (separatorIndex == -1) {
                    continue;
                }

                String text = currentLine.substring(0, separatorIndex);
                String indicesPart = currentLine.substring(separatorIndex + 3);

                String[] indices = indicesPart.split(",");
                for (String indexStr : indices) {
                    int index = Integer.parseInt(indexStr);
                    this.restoredLines.put(index, text);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении сжатого файла '" + compressedFileName + "': " + e.getMessage());
        }
    }

    private void generateRestoredFile(String restoredFileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(restoredFileName, StandardCharsets.UTF_8))) {
            for (int i = 0; i < this.restoredLines.size(); i++) {
                writer.println(this.restoredLines.get(i));
            }
        } catch (IOException e) {
            System.out.println("Ошибка при записи восстановленного файла '" + restoredFileName + "': " + e.getMessage());
        }
    }

    public void recoverFile(String compressedFileName, String restoredFileName) {
        readCompressedFileToMap(compressedFileName);
        generateRestoredFile(restoredFileName);
        System.out.println("Файл восстановлен: " + restoredFileName);
    }
}
