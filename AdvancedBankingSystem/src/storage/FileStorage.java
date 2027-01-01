package storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class FileStorage {

    private static final String DATA_DIRECTORY = "data";

    // Constructor
    public FileStorage() {

        File directory = new File(DATA_DIRECTORY);

        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    // Save objects to a file
    public void saveData(String fileName, Object data) {

        File file = new File(DATA_DIRECTORY, fileName);

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(file))) {

            output.writeObject(data);

            System.out.println(
                    "Data saved successfully: " + fileName
            );

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Error saving data: " + e.getMessage(), e
            );
        }
    }

    // Load objects from a file
    public Object loadData(String fileName) {

        File file = new File(DATA_DIRECTORY, fileName);

        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            throw new IllegalStateException(
                    "Error loading data: " + e.getMessage(), e
            );
        }
    }

    // Check whether a data file exists
    public boolean fileExists(String fileName) {

        File file = new File(DATA_DIRECTORY, fileName);

        return file.exists();
    }

    // Delete a data file
    public boolean deleteFile(String fileName) {

        File file = new File(DATA_DIRECTORY, fileName);

        if (file.exists()) {
            return file.delete();
        }

        return false;
    }
}