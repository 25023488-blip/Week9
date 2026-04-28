package org.example;

import org.testng.annotations.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.File;

public class OSPathTest {
    @Test
    void testFileExistsWithHardcodedPath() {
        // Cố tình dùng dấu gạch chéo ngược (\) của Windows
        // Đường dẫn này sẽ chạy đúng trên Windows nhưng SAI trên Ubuntu/macOS
        String path = "src\\main\\resources\\test.txt";

        File file = new File(path);
        System.out.println("Checking path: " + file.getAbsolutePath());

        assertTrue(file.exists(), "Lỗi: Không tìm thấy file tại " + path);
    }
}