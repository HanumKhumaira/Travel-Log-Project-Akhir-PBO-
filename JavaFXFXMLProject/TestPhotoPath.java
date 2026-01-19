import java.io.File;

public class TestPhotoPath {
    public static void main(String[] args) {
        String photoPath = "C:\\Users\\MSI MODERN 14\\Downloads\\PIXECT-20251229122152.jpg";
        
        File f = new File(photoPath);
        System.out.println("Test Photo Path: " + photoPath);
        System.out.println("File exists: " + f.exists());
        System.out.println("Is file: " + f.isFile());
        System.out.println("Can read: " + f.canRead());
        System.out.println("Absolute path: " + f.getAbsolutePath());
        
        // Test with file: prefix
        String fileUrl = "file:" + photoPath;
        System.out.println("\nFile URL: " + fileUrl);
    }
}
