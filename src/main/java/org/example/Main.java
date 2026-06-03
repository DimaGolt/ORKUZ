package org.example;

import org.cloudsimplus.brokers.DatacenterBroker;
import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.builders.tables.CloudletsTableBuilder;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.core.CloudSimPlus;

import java.util.List;

public class Main {

    static String STRATEGY =  "FIFO";
    //    static String STRATEGY =  "FIFO";

    public static void main(String[] args) {
        String workloadPath = "src/resources/data/workload_small.json";

        System.out.println("Starting CloudSim Plus Simulation. Strategy: " + STRATEGY);

        CloudSimPlus simulation = new CloudSimPlus();

        DatacenterFactory.createDatacenter(simulation);

        DatacenterBroker broker;
        if ("SJF".equalsIgnoreCase(STRATEGY)) {
            broker = new DatacenterBrokerSJF(simulation);
        } else {
            broker = new DatacenterBrokerSimple(simulation);
        }
        
        broker.submitVmList(VmFactory.createVms(20));
        
        // Load cloudlets from CSV file
        List<Cloudlet> cloudlets = CloudletReader.readCloudlets(workloadPath);
        broker.submitCloudletList(cloudlets);

        simulation.start();

        new CloudletsTableBuilder(broker.getCloudletFinishedList()).build();

        System.out.println("Simulation finished.");
    }
}
