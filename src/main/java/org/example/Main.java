package org.example;

import org.cloudsimplus.brokers.DatacenterBroker;
import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.builders.tables.CloudletsTableBuilder;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.core.CloudSimPlus;

import java.util.List;

public class Main {

    static String STRATEGY =  "SJF";
    //    static String STRATEGY =  "FIFO";

    public static void main(String[] args) {
        String workloadPath = "src/resources/data/workload_small.json";

        System.out.println("Starting CloudSim Plus Simulation.");
        System.out.println("Strategy: " + STRATEGY);

        CloudSimPlus simulation = new CloudSimPlus();

        DatacenterFactory.createDatacenter(simulation);

        DatacenterBroker broker;
        if ("SJF".equalsIgnoreCase(STRATEGY)) {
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

        System.out.println("\n--- SIMULATION SUMMARY ---");
        System.out.println("Strategy: " + STRATEGY);
        System.out.println("Cloudlets finished: " + finishedList.size());
        System.out.printf("Makespan: %.2f seconds\n", makespan);
        System.out.println("--------------------------\n");

        System.out.println("Simulation finished.");
    }
}
