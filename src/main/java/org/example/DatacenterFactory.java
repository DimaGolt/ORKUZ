package org.example;

import org.cloudsimplus.core.CloudSimPlus;
import org.cloudsimplus.datacenters.DatacenterSimple;
import org.cloudsimplus.hosts.Host;
import org.cloudsimplus.hosts.HostSimple;
import org.cloudsimplus.resources.Pe;
import org.cloudsimplus.resources.PeSimple;

import java.util.ArrayList;
import java.util.List;

/**
 * Factory class to create Datacenter.
 */
public class DatacenterFactory {
    
    /**
     * Creates a datacenter with hosts and PEs.
     *
     * @param simulation the simulation instance
     */
    public static void createDatacenter(CloudSimPlus simulation) {
        List<Host> hostList = new ArrayList<>();
        
        for (int h = 0; h < 10; h++) {
            List<Pe> peList = new ArrayList<>();
            for (int i = 0; i < Config.HOST_PES; i++) {
                peList.add(new PeSimple(Config.HOST_MIPS));
            }
            Host host = new HostSimple(Config.HOST_RAM, Config.HOST_BW, Config.HOST_STORAGE, peList);
            hostList.add(host);
        }

        new DatacenterSimple(simulation, hostList);
    }
}
