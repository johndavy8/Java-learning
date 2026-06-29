import java.io.*;
import java.nio.file.*;
import java.util.List;

/**
 * Core Java — File I/O & Serialization (Interview Masterclass)
 * 
 * Topics covered:
 * 1. Modern NIO.2 (Path & Files utility — Java 7/11+)
 * 2. Legacy I/O with Buffered Streams (BufferedReader / BufferedWriter)
 * 3. Try-With-Resources (AutoCloseable & preventing memory/resource leaks)
 * 4. File Metadata & Operations (Exists, Size, Delete)
 * 5. Serialization & Deserialization (Serializable interface & 'transient' keyword)
 * 
 * ⚠️ Interview Deep Dives:
 * - Why use BufferedReader/BufferedWriter over FileReader/FileWriter?
 * - What is Serialization and what does the 'transient' keyword do?
 * - How does Try-With-Resources work under the hood?
 */
public class FileIOBasics {

    private static final String NIO_FILE = "demo_nio.txt";
    private static final String BUFFERED_FILE = "demo_buffered.txt";
    private static final String SER_FILE = "user.ser";

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("      JAVA FILE I/O INTERVIEW MASTERY     ");
        System.out.println("==========================================\n");

        try {
            demoModernNIO();
            demoBufferedStreams();
            demoSerialization();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("I/O Error occurred: " + e.getMessage());
        } finally {
            cleanupFiles(); // Keep the workspace clean!
        }
    }

    // =========================================================================
    // 1. MODERN NIO.2 — Fast & Concise (Java 7 / Java 11+)
    // =========================================================================
    private static void demoModernNIO() throws IOException {
        System.out.println("--- 1. MODERN NIO.2 (Path & Files) ---");

        Path path = Path.of(NIO_FILE);

        // Writing string directly (Java 11+)
        String content = "Hello from Java NIO!\nLine 2: Mastering File I/O\nLine 3: Interview Ready\n";
        Files.writeString(path, content);
        System.out.println("✅ Wrote to file: " + path.toAbsolutePath());

        // Reading entire file as a single String (Java 11+)
        String readContent = Files.readString(path);
        System.out.println("📖 Read entire String:\n" + readContent.trim());

        // Reading line-by-line into a List
        List<String> lines = Files.readAllLines(path);
        System.out.println("📊 Total lines read: " + lines.size());
        System.out.println("Line 2 content: " + lines.get(1));

        // Metadata checks
        System.out.println("File exists? " + Files.exists(path));
        System.out.println("File size  : " + Files.size(path) + " bytes");
        System.out.println();
    }

    // =========================================================================
    // 2. BUFFERED STREAMS & TRY-WITH-RESOURCES
    // =========================================================================
    private static void demoBufferedStreams() {
        System.out.println("--- 2. BUFFERED STREAMS & TRY-WITH-RESOURCES ---");

        /*
         * ⚠️ INTERVIEW TIP: Why use BufferedReader/BufferedWriter?
         * - FileReader/FileWriter access the physical disk on EVERY single character read/write.
         * - Disk access is extremely slow!
         * - BufferedReader/BufferedWriter maintain an internal memory buffer (default 8KB).
         *   They read/write chunks of data from disk at once, vastly improving performance.
         * 
         * ⚠️ TRY-WITH-RESOURCES (Java 7+):
         * - Any object implementing 'AutoCloseable' placed in try(...) is automatically closed
         *   when the block exits, even if an exception is thrown! Eliminates ugly finally blocks.
         */

        // Writing using BufferedWriter inside Try-With-Resources
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BUFFERED_FILE))) {
            writer.write("Performance matters in File I/O.");
            writer.newLine(); // OS-independent newline
            writer.write("Always use buffered streams for large files!");
            System.out.println("✅ Successfully wrote using BufferedWriter.");
        } catch (IOException e) {
            System.err.println("Write error: " + e.getMessage());
        }

        // Reading using BufferedReader inside Try-With-Resources
        try (BufferedReader reader = new BufferedReader(new FileReader(BUFFERED_FILE))) {
            System.out.println("📖 Reading with BufferedReader:");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("  -> " + line);
            }
        } catch (IOException e) {
            System.err.println("Read error: " + e.getMessage());
        }
        System.out.println();
    }

    // =========================================================================
    // 3. SERIALIZATION & DESERIALIZATION (Interview Classic!)
    // =========================================================================
    private static void demoSerialization() throws IOException, ClassNotFoundException {
        System.out.println("--- 3. SERIALIZATION & DESERIALIZATION ---");

        UserProfile user = new UserProfile("johndavy", "SuperSecretPassword123", 28);
        System.out.println("Original Object : " + user);

        // 1. SERIALIZE: Convert Java Object into byte stream and save to disk
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SER_FILE))) {
            oos.writeObject(user);
            System.out.println("✅ Object serialized and saved to " + SER_FILE);
        }

        // 2. DESERIALIZE: Read byte stream from disk and reconstruct Java Object
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SER_FILE))) {
            UserProfile restoredUser = (UserProfile) ois.readObject();
            System.out.println("Restored Object : " + restoredUser);
        }

        /*
         * ⚠️ INTERVIEW DEEP DIVE: Notice the password field!
         * Why is password 'null' in the restored object?
         * Because it was marked with the 'transient' keyword!
         * 
         * 'transient' tells the JVM: "Do NOT include this field when serializing the object."
         * When deserialized, transient fields receive their default values (null for objects, 0 for primitives).
         * Used for sensitive data (passwords, PINs) or non-serializable objects (threads, file handles).
         */
        System.out.println();
    }

    // =========================================================================
    // 4. CLEANUP UTILITY
    // =========================================================================
    private static void cleanupFiles() {
        System.out.println("--- 4. CLEANUP ---");
        try {
            Files.deleteIfExists(Path.of(NIO_FILE));
            Files.deleteIfExists(Path.of(BUFFERED_FILE));
            Files.deleteIfExists(Path.of(SER_FILE));
            System.out.println("🧹 Cleaned up temporary demo files.");
        } catch (IOException e) {
            System.err.println("Cleanup failed: " + e.getMessage());
        }
    }
}

// =============================================================================
// HELPER CLASS FOR SERIALIZATION DEMO
// =============================================================================
/*
 * Must implement java.io.Serializable (Marker Interface — no methods to implement).
 * Tells JVM this object is safe to convert to a byte stream.
 */
class UserProfile implements Serializable {
    private static final long serialVersionUID = 1L; // Recommended version identifier

    private String username;
    private transient String password; // ⚠️ TRANSIENT: Will NOT be serialized!
    private int age;

    public UserProfile(String username, String password, int age) {
        this.username = username;
        this.password = password;
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("UserProfile{username='%s', password='%s', age=%d}", username, password, age);
    }
}
