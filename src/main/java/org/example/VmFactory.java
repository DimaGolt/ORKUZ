package org.example;

import org.cloudsimplus.vms.Vm;
import org.cloudsimplus.vms.VmSimple;

import java.util.ArrayList;
import java.util.List;

public class VmFactory {
    public static List<Vm> createVms(int count) {
        List<Vm> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Vm vm = new VmSimple(Config.VM_MIPS, Config.VM_PES);
            vm.setRam(Config.VM_RAM)
              .setBw(Config.VM_BW)
              .setSize(Config.VM_SIZE);
            list.add(vm);
        }
        return list;
    }
}
