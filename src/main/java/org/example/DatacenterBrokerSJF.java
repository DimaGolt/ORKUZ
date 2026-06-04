package org.example;

import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.core.CloudSimPlus;
import org.cloudsimplus.brokers.DatacenterBroker;

import java.util.Comparator;
import java.util.List;

/**
 * Broker implementing Shortest Job First (SJF) scheduling.
 * It sorts cloudlets by length before sending them to VMs.
 */
public class DatacenterBrokerSJF extends DatacenterBrokerSimple {

    /**
     * Constructor for SJF broker.
     *
     * @param simulation current simulation instance
     */
    public DatacenterBrokerSJF(CloudSimPlus simulation) {
        super(simulation);
    }

    /**
     * Submits cloudlets to the broker. 
     * Overridden to sort cloudlets by their MI length.
     *
     * @param list list of cloudlets
     * @return broker instance
     */
    @Override
    public DatacenterBroker submitCloudletList(List<? extends Cloudlet> list) {
        // sort by length ascending (SJF)
        list.sort(Comparator.comparingLong(Cloudlet::getLength));
        
        return super.submitCloudletList(list);
    }
}
