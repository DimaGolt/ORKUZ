package org.example;

import org.cloudsimplus.schedulers.cloudlet.CloudletSchedulerSpaceShared;
import org.cloudsimplus.vms.Vm;
import org.cloudsimplus.vms.VmSimple;

import java.util.ArrayList;
import java.util.List;

/**
 * Factory class to create VMs.
 */
public class VmFactory {
    
    /**
     * Creates a list of VMs with different MIPS.
     *
     * @param count number of VMs to create
     * @return list of VMs
     */
    public static List<Vm> createVms(int count) {
        List<Vm> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            // create heterogeneous VMs
            long mips = Config.VM_MIPS + (i % 3) * 500; 

            Vm vm = new VmSimple(mips, Config.VM_PES);
            vm.setRam(Config.VM_RAM)
              .setBw(Config.VM_BW)
              .setSize(Config.VM_SIZE)
              .setCloudletScheduler(new CloudletSchedulerSpaceShared());
            list.add(vm);
        }
        return list;
    }
}
