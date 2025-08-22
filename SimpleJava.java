package javaPrograms.fileeditor;

import java.util.Map;

public class SimpleJava {

    static Map<String, Boolean> map = Map.of("hi", true, "Verma", true);

    public static void main(String[] args) {
        new SimpleJava().run();
    }

    public void run() {
        FileEditor fileEditor = new FileEditor(
                "/Users/vkanishk/Desktop/alloydb/javaPrograms/fileeditor/doc.csv",
                "/Users/vkanishk/Desktop/alloydb/javaPrograms/fileeditor/version.text");

        // Thread 1
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                fileEditor.incrementMetaDataVersion();
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        });

        // Thread 2
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                fileEditor.incrementMetaDataVersion();
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        });

        // Start both threads
        t1.start();
        t2.start();

        // Wait for both to finish
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Now safely read metadata version
        String metaDataContent = fileEditor.readMetaData();
        System.out.println("final version = " + metaDataContent);
    }

}
