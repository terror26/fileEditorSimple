package javaPrograms.fileeditor;

import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

import javaPrograms.fileeditor.utility.FileUtiliity;

public class FileEditor {

    private final String filePath;
    private final String metaDataPath;
    private final ReentrantLock lock = new ReentrantLock();

    public FileEditor(String filePath, String metadataPath) {
        this.filePath = filePath;
        this.metaDataPath = metadataPath;
    }

    public String readFileContent() {
        try {
            String content = FileUtiliity.readFileContent(filePath);
            return content;
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + filePath, e);
        }
    }

    public String readMetaData() {
        try {
            String content = FileUtiliity.readFileContent(metaDataPath);
            return content;
        } catch (IOException e) {
            throw new RuntimeException("Error reading metadata file: " + filePath, e);
        }
    }

    public boolean incrementMetaDataVersion() {
        boolean status = false;
        lock.lock();
        try {
            incrementMetaDataVersionHelper(metaDataPath);
            status = true;
        } catch (IOException e) {
            throw new RuntimeException("Error updating metadata file: " + metaDataPath, e);
        } finally {
            lock.unlock();
        }
        return status;
    }

    private void incrementMetaDataVersionHelper(String filePath) throws IOException {
        String content = FileUtiliity.readFileContent(filePath);
        String[] strs = content.split(":");
        Integer version = Integer.valueOf(strs[1]);

        Integer newVersion = version + 1;
        String newContent = strs[0] + ":" + newVersion;
        FileUtiliity.saveContent(filePath, newContent);
    }

}
