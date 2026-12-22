
abstract class CloudFile {

    final double MAX_FILE_SIZE = 1000;
    String fileName;
    double fileSize;

    CloudFile(String fileName, double fileSize) {
        this.fileName = fileName;
        this.fileSize = fileSize;
    }

    void validateFile() {
        if (fileSize <= MAX_FILE_SIZE && fileSize > 0) {
            System.out.println("File is Valid");
        } else {
            System.out.println("Invalid File Size");
        }
    }

    abstract double calculateStorageCost();

    void displayDetails() {
        System.out.println("File Name: " + fileName);
        System.out.println("File Size: " + fileSize + " MB");
    }
}

class ImageFile extends CloudFile {

    ImageFile(String fileName, double fileSize) {
        super(fileName, fileSize);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String fileName, double fileSize) {
        super(fileName, fileSize);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String fileName, double fileSize) {
        super(fileName, fileSize);
    }

    @Override
    double calculateStorageCost() {
        return fileSize * 1;
    }
}

public class Cloud {
    public static void main(String[] args) {

        ImageFile i = new ImageFile("Photo.jpg", 100);
        VideoFile v = new VideoFile("Movie.mp4", 200);
        DocumentFile d = new DocumentFile("Notes.pdf", 50);

        System.out.println("Image File");
        i.displayDetails();
        i.validateFile();
        System.out.println("Storage Cost: " +
                           i.calculateStorageCost());

        System.out.println();

        System.out.println("Video File");
        v.displayDetails();
        v.validateFile();
        System.out.println("Storage Cost: " +
                           v.calculateStorageCost());

        System.out.println();

        System.out.println("Document File");
        d.displayDetails();
        d.validateFile();
        System.out.println("Storage Cost: " +
                           d.calculateStorageCost());
    }
}
