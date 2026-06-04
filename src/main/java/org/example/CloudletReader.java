package org.example;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.cloudlets.CloudletSimple;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility to read cloudlets from json file.
 */
public class CloudletReader {

    private static final double CPU_TO_MI_FACTOR = 1000000.0;
    private static final int MAX_CLOUDLETS = 1000;

    /**
     * Reads workload file and returns list of Cloudlets.
     *
     * @param filePath path to the file
     * @return list of read Cloudlets
     */
    public static List<Cloudlet> readCloudlets(String filePath) {
        List<Cloudlet> cloudletList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int count = 0;
            while ((line = br.readLine()) != null && count < MAX_CLOUDLETS) {
                try {
                    JsonObject jsonObject = JsonParser.parseString(line).getAsJsonObject();
                    
                    double cpuUsage = 0.0;
                    if (jsonObject.has("average_usage")) {
                        JsonObject usage = jsonObject.getAsJsonObject("average_usage");
                        if (usage.has("cpus")) {
                            cpuUsage = usage.get("cpus").getAsDouble();
                        }
                    }

                    long length = (long) (cpuUsage * CPU_TO_MI_FACTOR);
                    if (length <= 0) length = 1000;

                    int pesNumber = 1;
                    long fileSize = 300;
                    long outputSize = 300;

                    Cloudlet cloudlet = new CloudletSimple(length, pesNumber);
                    cloudlet.setFileSize(fileSize).setOutputSize(outputSize);
                    
                    cloudletList.add(cloudlet);
                    count++;
                } catch (Exception e) {
                    // System.err.println("Skipping malformed line: " + e.getMessage());
                }
            }
            System.out.println("Loaded " + cloudletList.size() + " cloudlets from " + filePath);
        } catch (IOException e) {
            System.err.println("Error reading workload file: " + e.getMessage());
        }
        
        return cloudletList;
    }
}
