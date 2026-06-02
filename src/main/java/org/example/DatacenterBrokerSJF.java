package org.example;

import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.core.CloudSimPlus;
import org.cloudsimplus.brokers.DatacenterBroker;

import java.util.Comparator;
import java.util.List;

/**
 * Custom Broker that implements Shortest Job First (SJF) scheduling.
 */
public class DatacenterBrokerSJF extends DatacenterBrokerSimple {

    public DatacenterBrokerSJF(CloudSimPlus simulation) {
        super(simulation);
    }

    /**
     * Overrides submission to sort Cloudlets by length (MI) before processing.
     */
    @Override
    public DatacenterBroker submitCloudletList(List<? extends Cloudlet> list) {
        // Sort cloudlets by length (MI) ascending
        list.sort(Comparator.comparingLong(Cloudlet::getLength));
        
        return super.submitCloudletList(list);
    }
}
