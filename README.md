This project demonstrates a simple thread-safe file editor in Java.
It uses ReentrantLock to ensure safe concurrent updates to a metadata file, simulating how multiple users (threads) might update shared state concurrently.


Flow -> SimpleJava 2 threads incrementing version 1000 times each with sleep -> FileEditor Updates the version.txt based on reentrant lock
