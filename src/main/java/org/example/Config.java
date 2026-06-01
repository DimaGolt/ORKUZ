package org.example;

public class Config {
    // Host Config
    public static final int HOST_PES = 4;
    public static final long HOST_MIPS = 1000;
    public static final int HOST_RAM = 1024;
    public static final long HOST_BW = 10000;
    public static final long HOST_STORAGE = 1000000;

    // VM Config
    public static final int VM_PES = 1;
    public static final int VM_MIPS = 1000;
    public static final int VM_RAM = 512;
    public static final long VM_BW = 1000;
    public static final long VM_SIZE = 10000;

    // Cloudlet Config
    public static final long CLOUDLET_LENGTH = 10000;
    public static final long CLOUDLET_FILE_SIZE = 300;
    public static final long CLOUDLET_OUTPUT_SIZE = 300;
    public static final int CLOUDLET_PES = 1;
}
