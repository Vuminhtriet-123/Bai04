package bank_system;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

public class PathDemo {
    public static String createPath(String... parts) {
        return Paths.get(parts[0], java.util.Arrays.copyOfRange(parts, 1, parts.length)).toString();
    }

    public static boolean createFile(String path) {
        File f = new File(path);
        try {
            f.getParentFile().mkdirs();
            return f.createNewFile();
        } catch (IOException e) {
            return false;
        }
    }
}