import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class CompressService {
    private final Map<String, List<Integer>> positions = new LinkedHashMap<>();
    private int fileLinesNumber = 0;

    private void compressFileToMap(String inputFileName) {
        this.positions.clear();
        this.fileLinesNumber = 0;

        try (Scanner scanner = new Scanner(new File(inputFileName), StandardCharsets.UTF_8)) {
            int lineNumber = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                this.positions.computeIfAbsent(line, key -> new ArrayList<>()).add(lineNumber);
                lineNumber++;
                this.fileLinesNumber++;
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла '" + inputFileName + "': " + e.getMessage());
        }
    }

    private void generateCompressedFile(String outputFileName) {
        int duplicateNumber = this.fileLinesNumber - this.positions.size();
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFileName, StandardCharsets.UTF_8))) {
            writer.println("Количество дубликатов:" + duplicateNumber);

            for (Map.Entry<String, List<Integer>> entry : this.positions.entrySet()) {
                String line = entry.getKey();
                StringJoiner indices = new StringJoiner(",");
                for (Integer index : entry.getValue()) {
                    indices.add(String.valueOf(index));
                }
                writer.println(line + "/|\\" + indices);
            }
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла '" + outputFileName + "': " + e.getMessage());
        }
    }

    public void compressFile(String inputFileName, String outputFileName) {
        compressFileToMap(inputFileName);
        generateCompressedFile(outputFileName);
        System.out.println("Файл записан: " + outputFileName);
    }
}
