public class FileManager {

    public void createFile(String name) {
        System.out.println("Creating file: " + name);
    }

    public void deleteFile(String name) {
        System.out.println("Deleting file: " + name);
    }

    public static void main(String[] args) {
        FileManager fm = new FileManager();
        fm.createFile("test.txt");
    }
}