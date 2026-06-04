package org.example;

import org.cloudsimplus.brokers.DatacenterBroker;
import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.builders.tables.CloudletsTableBuilder;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.core.CloudSimPlus;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        String workloadPath = "src/resources/data/workload_small.json";

        System.out.println("Starting CloudSim Plus Simulation.");
        
        List<String> strategies = List.of("FIFO", "SJF");
        List<SimulationResult> results = new ArrayList<>();

        for (String strategy : strategies) {
            System.out.println("\n--- Starting simulation for strategy: " + strategy + " ---");

            CloudSimPlus simulation = new CloudSimPlus();

            DatacenterFactory.createDatacenter(simulation);

            DatacenterBroker broker;
            if ("SJF".equalsIgnoreCase(strategy)) {
                broker = new DatacenterBrokerSJF(simulation);
            } else {
                broker = new DatacenterBrokerSimple(simulation);
            }
            
            broker.submitVmList(VmFactory.createVms(20));
            
            List<Cloudlet> cloudlets = CloudletReader.readCloudlets(workloadPath);
            broker.submitCloudletList(cloudlets);

            simulation.start();

            final List<Cloudlet> finishedList = broker.getCloudletFinishedList();
            new CloudletsTableBuilder(finishedList).build();

            double makespan = finishedList.stream()
                    .mapToDouble(Cloudlet::getFinishTime)
                    .max()
                    .orElse(0);
                    
            double totalWaitingTime = finishedList.stream()
                    .mapToDouble(Cloudlet::getStartWaitTime)
                    .sum();
            double averageWaitingTime = finishedList.isEmpty() ? 0 : totalWaitingTime / finishedList.size();

            System.out.println("\n--- SIMULATION SUMMARY ---");
            System.out.println("Strategy: " + strategy);
            System.out.println("Cloudlets finished: " + finishedList.size());
            System.out.printf("Makespan: %.2f seconds\n", makespan);
            System.out.printf("Average Waiting Time: %.2f seconds\n", averageWaitingTime);
            System.out.println("--------------------------\n");

            results.add(new SimulationResult(strategy, makespan, averageWaitingTime));
        }

        System.out.println("Simulation finished.");
        
        ResultsExporter.exportToCsv(results, "results.csv");
    }
}