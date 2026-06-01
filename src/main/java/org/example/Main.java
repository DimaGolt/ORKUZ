package org.example;

import org.cloudsimplus.brokers.DatacenterBroker;
import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.builders.tables.CloudletsTableBuilder;
import org.cloudsimplus.core.CloudSimPlus;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting CloudSim Plus Simulation (Refactored)...");

        CloudSimPlus simulation = new CloudSimPlus();

        DatacenterFactory.createDatacenter(simulation);

        DatacenterBroker broker = new DatacenterBrokerSimple(simulation);
        
        broker.submitVmList(VmFactory.createVms(2));
        broker.submitCloudletList(CloudletFactory.createCloudlets(5));

        simulation.start();

        new CloudletsTableBuilder(broker.getCloudletFinishedList()).build();

        System.out.println("Simulation finished.");
    }
}
