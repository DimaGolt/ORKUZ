package org.example;

import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.cloudlets.CloudletSimple;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CloudletReader {

    private static final double CPU_TO_MI_FACTOR = 100000.0;

    public static List<Cloudlet> readCloudlets(String filePath) {
        List<Cloudlet> cloudletList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                long length = (long) (Double.parseDouble(values[6]) * CPU_TO_MI_FACTOR);
                int pesNumber = 1;
                long fileSize = 300;
                long outputSize = 300;

                Cloudlet cloudlet = new CloudletSimple(length, pesNumber);
                cloudlet.setFileSize(fileSize).setOutputSize(outputSize);
                
                cloudletList.add(cloudlet);
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error reading workload file: " + e.getMessage());
        }
        
        return cloudletList;
    }
}
