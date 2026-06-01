package org.example;

import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.cloudlets.CloudletSimple;

import java.util.ArrayList;
import java.util.List;

public class CloudletFactory {
    public static List<Cloudlet> createCloudlets(int count) {
        List<Cloudlet> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            Cloudlet cloudlet = new CloudletSimple(Config.CLOUDLET_LENGTH, Config.CLOUDLET_PES);
            cloudlet.setFileSize(Config.CLOUDLET_FILE_SIZE)
                    .setOutputSize(Config.CLOUDLET_OUTPUT_SIZE);
            list.add(cloudlet);
        }
        return list;
    }
}
