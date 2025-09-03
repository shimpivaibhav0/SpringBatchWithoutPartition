package com.spring.SpringBatch.demo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

public class BillionRecordsGenerator {
    private static final long TOTAL_ROWS = 1_0_000_000L;
    private static final int THREAD_COUNT = 8;
    private static final long CHUNK_SIZE = TOTAL_ROWS / THREAD_COUNT;
    private static final String[] GENDERS = {"Male", "Female", "Other"};
    private static final String[] FIRST_NAMES = {"Vaibhav", "Aryan", "Neha", "Priya", "Ravi", "Ajay"};
    private static final String[] LAST_NAMES = {"Sharma", "Verma", "Patel", "Singh", "Kumar", "Shimpi"};
    private static final Random random = new Random();

    public static void main(String[] args) throws InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);
        List<Future<File>> futures = new ArrayList<>();

        for (int i = 0; i < THREAD_COUNT; i++) {
            long startId = i * CHUNK_SIZE + 1;
            long endId = (i == THREAD_COUNT - 1) ? TOTAL_ROWS : startId + CHUNK_SIZE - 1;
            int threadNum = i;
            futures.add(executor.submit(() -> generateChunk(startId, endId, threadNum)));
        }

        executor.shutdown();
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        mergeFiles(futures, "billion_records.csv");
        System.out.println("CSV generation complete.");
    }

    private static File generateChunk(long startId, long endId, int threadNum) throws IOException {
        File file = new File("chunk_" + threadNum + ".csv");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            if (startId == 1) writer.write("id,firstName,lastName,gender,salary,contact\n");

            Random random = new Random();
            for (long i = startId; i <= endId; i++) {
                String firstName = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
                String lastName = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
                String gender = GENDERS[random.nextInt(GENDERS.length)];
                int salary = 30000 + random.nextInt(200000);
                String contact = "9" + String.format("%09d", i);

                writer.write(String.format("%d,%s,%s,%s,%d,%s\n", i, firstName, lastName, gender, salary, contact));
            }
        }
        return file;
    }

    private static void mergeFiles(List<Future<File>> futures, String outputFileName) throws InterruptedException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFileName))) {
            for (Future<File> future : futures) {
                File chunk = future.get();
                try (BufferedReader reader = new BufferedReader(new FileReader(chunk))) {
                    String line;
                    boolean skipHeader = chunk.getName().equals("chunk_0.csv") ? false : true;
                    while ((line = reader.readLine()) != null) {
                        if (skipHeader && line.startsWith("id,")) continue;
                        writer.write(line);
                        writer.newLine();
                    }
                }
                chunk.delete(); // Clean up
            }
        } catch (IOException | ExecutionException e) {
            e.printStackTrace();
        }
    }
}
