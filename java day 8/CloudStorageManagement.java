abstract class CloudFile {
    static final double MAX_FILE_SIZE_MB = 500.0;
    private final String fileName;
    protected final double sizeMB;

    CloudFile(String fileName, double sizeMB) {
        this.fileName = fileName;
        this.sizeMB = sizeMB;
    }

    boolean validateFile() {
        boolean valid = sizeMB > 0 && sizeMB <= MAX_FILE_SIZE_MB;
        System.out.println(fileName + (valid ? " is valid." : " is invalid."));
        return valid;
    }

    abstract double calculateStorageCost();

    void displayFileDetails() {
        System.out.println("File: " + fileName + ", Size: " + sizeMB + " MB");
        if (validateFile()) {
            System.out.printf("Storage cost: %.2f%n", calculateStorageCost());
        }
    }
}

class ImageFile extends CloudFile {
    ImageFile(String name, double size) { super(name, size); }

    @Override
    double calculateStorageCost() {
        return sizeMB * 0.10;
    }
}

class VideoFile extends CloudFile {
    VideoFile(String name, double size) { super(name, size); }

    @Override
    double calculateStorageCost() {
        return sizeMB * 0.25;
    }
}

class DocumentFile extends CloudFile {
    DocumentFile(String name, double size) { super(name, size); }

    @Override
    double calculateStorageCost() {
        return sizeMB * 0.05;
    }
}

public class CloudStorageManagement {
    public static void main(String[] args) {
        CloudFile[] files = {
            new ImageFile("photo.jpg", 20),
            new VideoFile("lecture.mp4", 200),
            new DocumentFile("notes.pdf", 5)
        };

        for (CloudFile file : files) {
            file.displayFileDetails();
            System.out.println();
        }
    }
}
