package org.example;

import org.cloudsimplus.brokers.DatacenterBroker;
import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.builders.tables.CloudletsTableBuilder;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.cloudlets.CloudletSimple;
import org.cloudsimplus.core.CloudSimPlus;
import org.cloudsimplus.datacenters.Datacenter;
import org.cloudsimplus.datacenters.DatacenterSimple;
import org.cloudsimplus.hosts.Host;
import org.cloudsimplus.hosts.HostSimple;
import org.cloudsimplus.resources.Pe;
import org.cloudsimplus.resources.PeSimple;
import org.cloudsimplus.vms.Vm;
import org.cloudsimplus.vms.VmSimple;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting CloudSim Plus PoC Simulation...");

        // Use CloudSimPlus instead of CloudSim
        CloudSimPlus simulation = new CloudSimPlus();

        // 1. Create Datacenter and its Host
        createDatacenter(simulation);

        // 2. Create Broker
        DatacenterBroker broker0 = new DatacenterBrokerSimple(simulation);

        // 3. Create 2 VMs
        List<Vm> vmList = createVms();
        broker0.submitVmList(vmList);

        // 4. Create 5 Cloudlets
        List<Cloudlet> cloudletList = createCloudlets();
        broker0.submitCloudletList(cloudletList);

        // 5. Start Simulation
        simulation.start();

        // 6. Print Results using the correct CloudletsTableBuilder
        final List<Cloudlet> finishedCloudlets = broker0.getCloudletFinishedList();
        new CloudletsTableBuilder(finishedCloudlets).build();

        System.out.println("Simulation finished.");
    }

    private static Datacenter createDatacenter(CloudSimPlus simulation) {
        List<Host> hostList = new ArrayList<>();
        List<Pe> peList = new ArrayList<>();

        // Create 1 Host with 4 PEs
        for (int i = 0; i < 4; i++) {
            peList.add(new PeSimple(1000));
        }

        Host host = new HostSimple(1024, 10000, 1000000, peList);
        hostList.add(host);

        return new DatacenterSimple(simulation, hostList);
    }

    private static List<Vm> createVms() {
        List<Vm> list = new ArrayList<>();
        // VM parameters
        int mips = 1000;
        long size = 10000; // image size (MB)
        int ram = 512; // VM memory (MB)
        long bw = 1000; // bandwidth
        int pesNumber = 1; // number of CPUs

        for (int i = 0; i < 2; i++) {
            Vm vm = new VmSimple(mips, pesNumber);
            vm.setRam(ram).setBw(bw).setSize(size);
            list.add(vm);
        }
        return list;
    }

    private static List<Cloudlet> createCloudlets() {
        List<Cloudlet> list = new ArrayList<>();
        // Cloudlet parameters
        long length = 10000;
        long fileSize = 300;
        long outputSize = 300;
        int pesNumber = 1;

        for (int i = 0; i < 5; i++) {
            Cloudlet cloudlet = new CloudletSimple(length, pesNumber);
            cloudlet.setFileSize(fileSize).setOutputSize(outputSize);
            list.add(cloudlet);
        }
        return list;
    }
}
