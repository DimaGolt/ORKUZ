package org.example;

import org.cloudsimplus.brokers.DatacenterBroker;
import org.cloudsimplus.builders.tables.CloudletsTableBuilder;
import org.cloudsimplus.core.CloudSimPlus;

public class Main {

    static String STRATEGY =  "SJF";
    //    static String STRATEGY =  "FIFO";

    public static void main(String[] args) {
        System.out.println("Starting CloudSim Plus Simulation. Strategy: " + STRATEGY);

        CloudSimPlus simulation = new CloudSimPlus();

        DatacenterFactory.createDatacenter(simulation);

        DatacenterBroker broker;
        broker = new DatacenterBrokerSJF(simulation);

        broker.submitVmList(VmFactory.createVms(2));
        broker.submitCloudletList(CloudletFactory.createCloudlets(5));

        simulation.start();

        new CloudletsTableBuilder(broker.getCloudletFinishedList()).build();

        System.out.println("Simulation finished.");
    }
}
