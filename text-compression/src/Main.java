import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path directory = Path.of("text-compression");
        if (!Files.isDirectory(directory)) {
            directory = Path.of(".");
        }

        CompressService compressService = new CompressService();
        compressService.compressFile(
                directory.resolve("compression-input.txt").toString(),
                directory.resolve("compression-output.txt").toString());

        RecoveryService recoveryService = new RecoveryService();
        recoveryService.recoverFile(
                directory.resolve("recovery-input.txt").toString(),
                directory.resolve("recovery-output.txt").toString());
    }
}
