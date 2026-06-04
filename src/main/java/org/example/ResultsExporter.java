package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ResultsExporter {

    public static void exportToCsv(List<SimulationResult> results, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println("Strategy,Makespan,AverageWaitingTime");
            for (SimulationResult res : results) {
                // write to file
                writer.print(res.strategy() + "," + res.makespan() + "," + res.averageWaitingTime() + "\n");
            }
            System.out.println("Exported results to " + fileName);
        } catch (IOException e) {
            System.err.println("Error while exporting results to CSV: " + e.getMessage());
        }
    }
}
